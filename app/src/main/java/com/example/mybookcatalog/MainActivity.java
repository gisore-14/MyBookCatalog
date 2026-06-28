package com.example.mybookcatalog;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private List<Book> allBooks;
    private EditText etSearch;
    private View searchBarContainer;
    private View catalogLayout;
    private TextView emptyView;
    private BottomNavigationView bottomNav;

    // Homepage Category Sections
    private RecyclerView rvCategorySections;
    private CategorySectionAdapter categorySectionAdapter;
    private List<String> displayCategories;
    private Map<String, List<Book>> booksByCategory;

    // Search Results
    private RecyclerView searchResultRecyclerView;
    private BookAdapter searchResultAdapter;

    // Profile Components
    private View profileContainer;
    private View layoutGuest, layoutLoggedInProfile;
    private TextView tvProfileName;

    // Banner variables
    private ViewPager2 viewPagerBanner;
    private View collapsingToolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize Views
        etSearch = findViewById(R.id.etSearch);
        searchBarContainer = findViewById(R.id.searchBarContainer);
        catalogLayout = findViewById(R.id.catalogLayout);
        emptyView = findViewById(R.id.emptyView);
        bottomNav = findViewById(R.id.bottomNav);
        collapsingToolbar = findViewById(R.id.collapsingToolbar);

        profileContainer = findViewById(R.id.profileContainer);
        layoutGuest = findViewById(R.id.layoutGuest);
        layoutLoggedInProfile = findViewById(R.id.layoutLoggedInProfile);
        tvProfileName = findViewById(R.id.tvProfileName);

        setupBannerSlideshow();

        // Data Loading from Repository
        allBooks = BookRepository.getAllBooks();
        groupBooksByCategory();

        // Setup Category Sections (Professional Homepage Arrangement)
        rvCategorySections = findViewById(R.id.rvCategorySections);
        rvCategorySections.setLayoutManager(new LinearLayoutManager(this));
        categorySectionAdapter = new CategorySectionAdapter(displayCategories, booksByCategory);
        rvCategorySections.setAdapter(categorySectionAdapter);

        // Setup Search Results Grid
        searchResultRecyclerView = findViewById(R.id.searchResultRecyclerView);
        searchResultRecyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        searchResultAdapter = new BookAdapter(new ArrayList<>());
        searchResultRecyclerView.setAdapter(searchResultAdapter);

        // Search Logic
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterSearch(s.toString());
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });

        // Navigation Logic
        bottomNav.setOnNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                showScreen("shop");
                return true;
            } else if (id == R.id.nav_wishlist) {
                showScreen("wishlist");
                return true;
            } else if (id == R.id.nav_profile) {
                showScreen("profile");
                return true;
            }
            return false;
        });

        showScreen("shop");
    }

    private void groupBooksByCategory() {
        displayCategories = Arrays.asList("History", "Science", "Technology & ICT", "Fiction", "Wellness & Psychology", "Academic & TVET Study");
        booksByCategory = new HashMap<>();
        for (String cat : displayCategories) {
            booksByCategory.put(cat, BookRepository.getBooksByCategory(cat));
        }
    }

    private void filterSearch(String query) {
        if (query.isEmpty()) {
            searchResultRecyclerView.setVisibility(View.GONE);
            rvCategorySections.setVisibility(View.VISIBLE);
            return;
        }

        List<Book> filtered = new ArrayList<>();
        for (Book b : allBooks) {
            if (b.getTitle().toLowerCase().contains(query.toLowerCase()) || 
                b.getAuthor().toLowerCase().contains(query.toLowerCase())) {
                filtered.add(b);
            }
        }
        searchResultAdapter.updateList(filtered);
        rvCategorySections.setVisibility(View.GONE);
        searchResultRecyclerView.setVisibility(View.VISIBLE);
    }

    private void setupBannerSlideshow() {
        viewPagerBanner = findViewById(R.id.viewPagerBanner);
        TabLayout tabLayout = findViewById(R.id.tabLayoutIndicator);

        List<Banner> banners = new ArrayList<>();
        banners.add(new Banner("The Library Collection", "Expand your knowledge today.", "https://images.unsplash.com/photo-1481627546659-338d77bb0683?auto=format&fit=crop&w=1920&q=100"));
        banners.add(new Banner("Academic Excellence", "Top resources for TVET students.", "https://images.unsplash.com/photo-1524995997946-a1c2e315a42f?auto=format&fit=crop&w=1920&q=100"));

        BannerAdapter bannerAdapter = new BannerAdapter(banners, () -> {
            showScreen("shop");
            bottomNav.setSelectedItemId(R.id.nav_home);
        });
        viewPagerBanner.setAdapter(bannerAdapter);
        new TabLayoutMediator(tabLayout, viewPagerBanner, (tab, position) -> {}).attach();
    }

    private void showScreen(String screen) {
        catalogLayout.setVisibility(View.GONE);
        profileContainer.setVisibility(View.GONE);
        emptyView.setVisibility(View.GONE);
        searchBarContainer.setVisibility(View.GONE);
        collapsingToolbar.setVisibility(View.GONE);

        switch (screen) {
            case "shop":
                catalogLayout.setVisibility(View.VISIBLE);
                searchBarContainer.setVisibility(View.VISIBLE);
                collapsingToolbar.setVisibility(View.VISIBLE);
                rvCategorySections.setVisibility(View.VISIBLE);
                searchResultRecyclerView.setVisibility(View.GONE);
                break;
            case "wishlist":
                catalogLayout.setVisibility(View.VISIBLE);
                loadWishlistView();
                break;
            case "profile":
                profileContainer.setVisibility(View.VISIBLE);
                updateProfileUI();
                break;
        }
    }

    private void loadWishlistView() {
        AuthManager auth = AuthManager.getInstance();
        if (auth.isGuest()) {
            emptyView.setVisibility(View.VISIBLE);
            emptyView.setText("Please Login to see your Wishlist");
            return;
        }
        List<String> wishlistIds = WishlistManager.getInstance().getWishlistBookIds();
        List<Book> wishlistBooks = new ArrayList<>();
        for (Book book : allBooks) {
            if (wishlistIds.contains(book.getId())) wishlistBooks.add(book);
        }

        if (wishlistBooks.isEmpty()) {
            emptyView.setVisibility(View.VISIBLE);
            emptyView.setText("Your Wishlist is empty.");
        } else {
            searchResultRecyclerView.setVisibility(View.VISIBLE);
            searchResultAdapter.updateList(wishlistBooks);
            rvCategorySections.setVisibility(View.GONE);
        }
    }

    private void updateProfileUI() {
        AuthManager auth = AuthManager.getInstance();
        layoutGuest.setVisibility(auth.isGuest() ? View.VISIBLE : View.GONE);
        layoutLoggedInProfile.setVisibility(!auth.isGuest() ? View.VISIBLE : View.GONE);
        
        if (!auth.isGuest()) {
            tvProfileName.setText("Hello, " + auth.getCurrentUser().getUsername());
        }
    }
}
