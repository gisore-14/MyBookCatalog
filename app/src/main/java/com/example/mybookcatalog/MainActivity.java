package com.example.mybookcatalog;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView bookRecyclerView;
    private BookAdapter bookAdapter;
    private List<Book> allBooks;
    private FloatingActionButton fabAddBook;
    private EditText etSearch;
    private View searchBarContainer;
    private View catalogLayout;
    private TextView emptyView;
    private BottomNavigationView bottomNav;

    // Profile Layouts
    private View profileContainer;
    private View layoutGuest, layoutBuyer, layoutSeller, layoutAdmin;
    private View featuredTitle, bestsellerRecyclerView, footerSection;
    private RecyclerView rvSellerListings;

    // Banner variables
    private ViewPager2 viewPagerBanner;
    private View collapsingToolbar;
    private Handler bannerHandler = new Handler(Looper.getMainLooper());
    private Runnable bannerRunnable;

    private String currentScreen = "shop";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        fabAddBook = findViewById(R.id.fabAddBook);
        ImageButton btnAccount = findViewById(R.id.btnAccount);
        etSearch = findViewById(R.id.etSearch);
        searchBarContainer = findViewById(R.id.searchBarContainer);
        catalogLayout = findViewById(R.id.catalogLayout);
        emptyView = findViewById(R.id.emptyView);
        bottomNav = findViewById(R.id.bottomNav);

        // Profile components
        profileContainer = findViewById(R.id.profileContainer);
        layoutGuest = findViewById(R.id.layoutGuest);
        layoutBuyer = findViewById(R.id.layoutBuyer);
        layoutSeller = findViewById(R.id.layoutSeller);
        layoutAdmin = findViewById(R.id.layoutAdmin);
        rvSellerListings = findViewById(R.id.rvSellerListings);

        // Home page components to hide when profile is shown
        featuredTitle = findViewById(R.id.featuredTitle);
        bestsellerRecyclerView = findViewById(R.id.bestsellerRecyclerView);
        footerSection = findViewById(R.id.footerSection);
        collapsingToolbar = findViewById(R.id.collapsingToolbar);

        // 1. Setup Slideshow
        setupBannerSlideshow();

        // 2. Setup Categories Sidebar (Updated with the complete list)
        RecyclerView categoryRecyclerView = findViewById(R.id.categoryRecyclerView);
        categoryRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        List<String> categories = Arrays.asList(
            "All", 
            "Fiction", 
            "Fantasy", 
            "Sci-Fi", 
            "Historical Fiction", 
            "Mystery & Thriller", 
            "Poetry", 
            "History", 
            "Biographies & Memoirs", 
            "Business & Economics", 
            "Technology & ICT", 
            "Engineering & Electrical", 
            "Wellness & Psychology", 
            "Academic & TVET Stud"
        );

        CategoryAdapter categoryAdapter = new CategoryAdapter(categories, category -> {
            filterBooksByCategory(category);
            // Switch to shop screen if not already there
            showScreen("shop");
            bottomNav.setSelectedItemId(R.id.nav_home);
        });
        categoryRecyclerView.setAdapter(categoryAdapter);

        // 3. Setup Book Grid
        bookRecyclerView = findViewById(R.id.recyclerView);
        bookRecyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        allBooks = new ArrayList<>();
        loadDummyData();

        bookAdapter = new BookAdapter(allBooks);
        bookRecyclerView.setAdapter(bookAdapter);

        // Bestsellers Shelf setup
        RecyclerView bestsellerRv = findViewById(R.id.bestsellerRecyclerView);
        bestsellerRv.setAdapter(new BookAdapter(new ArrayList<>(allBooks.subList(0, Math.min(allBooks.size(), 4)))));

        // 4. Search Logic
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterSearch(s.toString());
                showScreen("shop");
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });

        // 5. Navigation Logic
        bottomNav.setOnNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                showScreen("shop");
                return true;
            } else if (id == R.id.nav_wishlist) {
                showScreen("wishlist");
                return true;
            } else if (id == R.id.nav_cart) {
                showScreen("cart");
                return true;
            } else if (id == R.id.nav_profile) {
                showScreen("profile");
                return true;
            }
            return false;
        });

        btnAccount.setOnClickListener(v -> showRoleSwitchDialog());
        
        // Profile Button Listeners
        findViewById(R.id.btnLoginGuest).setOnClickListener(v -> showRoleSwitchDialog());
        findViewById(R.id.btnRegisterGuest).setOnClickListener(v -> Toast.makeText(this, "Opening Registration...", Toast.LENGTH_SHORT).show());
        findViewById(R.id.btnAddBookSeller).setOnClickListener(v -> Toast.makeText(this, "Listing added to Store Stock!", Toast.LENGTH_SHORT).show());

        fabAddBook.setOnClickListener(v -> Toast.makeText(this, "Opening Listing Editor...", Toast.LENGTH_SHORT).show());

        updateUIForRole();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if ("wishlist".equals(currentScreen)) {
            loadWishlistView();
        }
    }

    private void setupBannerSlideshow() {
        viewPagerBanner = findViewById(R.id.viewPagerBanner);
        TabLayout tabLayout = findViewById(R.id.tabLayoutIndicator);

        List<Banner> banners = new ArrayList<>();
        // High-intensity architectural photography
        banners.add(new Banner("Modern Horizons", "Explore the structural beauty of contemporary design.", "https://images.unsplash.com/photo-1486406146926-c627a92ad1ab?auto=format&fit=crop&w=1920&q=100"));
        banners.add(new Banner("Urban Geometry", "The intersection of art and engineering in our cities.", "https://images.unsplash.com/photo-1511818966892-d7d671e672a2?auto=format&fit=crop&w=1920&q=100"));
        banners.add(new Banner("Steel & Glass", "A deep dive into the transparency of modern spaces.", "https://images.unsplash.com/photo-1487958449943-2429e8be8625?auto=format&fit=crop&w=1920&q=100"));
        banners.add(new Banner("Brutalist Majesty", "Strength and simplicity in monumental architecture.", "https://images.unsplash.com/photo-1497366216548-37526070297c?auto=format&fit=crop&w=1920&q=100"));

        BannerAdapter bannerAdapter = new BannerAdapter(banners, () -> {
            filterBooksByCategory("All");
            showScreen("shop");
            bottomNav.setSelectedItemId(R.id.nav_home);
        });
        viewPagerBanner.setAdapter(bannerAdapter);

        new TabLayoutMediator(tabLayout, viewPagerBanner, (tab, position) -> {}).attach();

        bannerRunnable = new Runnable() {
            @Override
            public void run() {
                int currentItem = viewPagerBanner.getCurrentItem();
                int nextItem = (currentItem + 1) % banners.size();
                viewPagerBanner.setCurrentItem(nextItem, true);
                bannerHandler.postDelayed(this, 5000);
            }
        };
        startBannerRotation();
    }

    private void startBannerRotation() {
        bannerHandler.removeCallbacks(bannerRunnable);
        bannerHandler.postDelayed(bannerRunnable, 5000);
    }

    private void stopBannerRotation() {
        bannerHandler.removeCallbacks(bannerRunnable);
    }

    /**
     * Marketplace View State Controller
     * Dynamically restores the visibility of the homepage grid, promotional banner, and search bar.
     */
    private void loadMarketplaceView() {
        bookRecyclerView.setVisibility(View.VISIBLE);
        emptyView.setVisibility(View.GONE);
        featuredTitle.setVisibility(View.VISIBLE);
        bestsellerRecyclerView.setVisibility(View.VISIBLE);
        footerSection.setVisibility(View.VISIBLE);
        collapsingToolbar.setVisibility(View.VISIBLE);
        if (searchBarContainer != null) searchBarContainer.setVisibility(View.VISIBLE);
        startBannerRotation();
    }

    private void showScreen(String screen) {
        this.currentScreen = screen;
        AuthManager auth = AuthManager.getInstance();
        catalogLayout.setVisibility(View.VISIBLE); // Keep sidebar visible
        profileContainer.setVisibility(View.GONE);
        bookRecyclerView.setVisibility(View.GONE);
        emptyView.setVisibility(View.VISIBLE);
        
        featuredTitle.setVisibility(View.GONE);
        bestsellerRecyclerView.setVisibility(View.GONE);
        footerSection.setVisibility(View.GONE);
        collapsingToolbar.setVisibility(View.GONE);
        if (searchBarContainer != null) searchBarContainer.setVisibility(View.GONE);
        stopBannerRotation();

        switch (screen) {
            case "shop":
                loadMarketplaceView();
                bookAdapter.updateList(allBooks);
                break;
            case "wishlist":
                loadWishlistView();
                break;
            case "cart":
                if (auth.isGuest()) {
                    emptyView.setText("Please Login to use the Cart");
                } else {
                    int cartSize = CartManager.getInstance().getCartItems().size();
                    emptyView.setText("Cart: " + cartSize + " items\nTotal: KSh " + CartManager.getInstance().getTotal());
                }
                break;
            case "profile":
                emptyView.setVisibility(View.GONE);
                profileContainer.setVisibility(View.VISIBLE);
                updateProfileUI();
                break;
        }
    }

    private void loadWishlistView() {
        AuthManager auth = AuthManager.getInstance();
        if (auth.isGuest()) {
            bookRecyclerView.setVisibility(View.GONE);
            emptyView.setVisibility(View.VISIBLE);
            emptyView.setText("Please Login to see your Wishlist");
            return;
        }

        List<String> wishlistIds = WishlistManager.getInstance().getWishlistBookIds();
        List<Book> wishlistBooks = new ArrayList<>();
        for (Book book : allBooks) {
            if (wishlistIds.contains(book.getId())) {
                wishlistBooks.add(book);
            }
        }

        if (wishlistBooks.isEmpty()) {
            bookRecyclerView.setVisibility(View.GONE);
            emptyView.setVisibility(View.VISIBLE);
            emptyView.setText("Your Wishlist is empty.\nStart hearting books!");
        } else {
            emptyView.setVisibility(View.GONE);
            bookRecyclerView.setVisibility(View.VISIBLE);
            bookAdapter.updateList(wishlistBooks);
        }
    }

    private void updateProfileUI() {
        AuthManager auth = AuthManager.getInstance();
        layoutGuest.setVisibility(View.GONE);
        layoutBuyer.setVisibility(View.GONE);
        layoutSeller.setVisibility(View.GONE);
        layoutAdmin.setVisibility(View.GONE);

        switch (auth.getCurrentUser().getRole()) {
            case GUEST:
                layoutGuest.setVisibility(View.VISIBLE);
                break;
            case BUYER:
                layoutBuyer.setVisibility(View.VISIBLE);
                ((TextView)findViewById(R.id.tvBuyerName)).setText("Hello, " + auth.getCurrentUser().getUsername() + "!");
                break;
            case SELLER:
                layoutSeller.setVisibility(View.VISIBLE);
                setupSellerDashboard();
                break;
            case ADMIN:
                layoutAdmin.setVisibility(View.VISIBLE);
                break;
        }
    }

    private void setupSellerDashboard() {
        AuthManager auth = AuthManager.getInstance();
        ((TextView)findViewById(R.id.tvStoreName)).setText(auth.getCurrentUser().getUsername() + "'s Operational HQ");
        
        ((TextView)findViewById(R.id.tvSellerRevenue)).setText("KSh 142,800");
        ((TextView)findViewById(R.id.tvSellerOrders)).setText("64");
        ((TextView)findViewById(R.id.tvSellerCustomers)).setText("52");

        rvSellerListings.setLayoutManager(new LinearLayoutManager(this));
        
        List<Book> sellerBooks = new ArrayList<>();
        for(Book b : allBooks) {
            if (b.getSellerId().equals("s1") || b.getSellerId().equals("s2")) {
                sellerBooks.add(b);
            }
        }
        SellerStockAdapter stockAdapter = new SellerStockAdapter(sellerBooks);
        rvSellerListings.setAdapter(stockAdapter);
    }

    private void updateUIForRole() {
        AuthManager auth = AuthManager.getInstance();
        fabAddBook.setVisibility((auth.isSeller() || auth.isAdmin()) ? View.VISIBLE : View.GONE);
        
        bottomNav.getMenu().findItem(R.id.nav_profile).setTitle(auth.isSeller() ? "My Store" : "Profile");

        if (profileContainer.getVisibility() == View.VISIBLE) {
            updateProfileUI();
        } else {
            showScreen("shop");
            bottomNav.setSelectedItemId(R.id.nav_home);
        }
    }

    private void showRoleSwitchDialog() {
        String[] roles = {"Guest", "Buyer", "Seller", "Admin"};
        new AlertDialog.Builder(this)
               .setTitle("Switch User Role")
               .setItems(roles, (dialog, which) -> {
                   User.Role selectedRole = User.Role.values()[which];
                   AuthManager.getInstance().login(roles[which], selectedRole);
                   updateUIForRole();
               })
               .show();
    }

    private void loadDummyData() {
        allBooks.add(new Book("1", "The Last Ember", "Daniel Roth", Arrays.asList("Fiction", "Mystery & Thriller"), 
                "A former archaeologist is pulled into a deadly conspiracy.", 
                R.drawable.thelastember, 1100.0, 52, "ISBN-001", "s1", "Prestige Books", 4.5));
        
        allBooks.add(new Book("2", "Quantum Mirage", "Lila Chen", Arrays.asList("Sci-Fi", "Technology & ICT"), 
                "In a future where time travel is illegal.", 
                R.drawable.quantummirage, 1350.0, 18, "ISBN-002", "s2", "Global Reads", 4.8));
        
        allBooks.add(new Book("3", "Roots & Wings", "Maria Esteban", Arrays.asList("Fiction"), 
                "A moving generational story.", 
                R.drawable.rootandwings, 950.0, 45, "ISBN-003", "s1", "Prestige Books", 4.7));
        
        allBooks.add(new Book("4", "The Mind Sculptor", "Dr. Evan Shaw", Arrays.asList("Wellness & Psychology"), 
                "A look at neuroplasticity.", 
                R.drawable.themindsculptor, 1500.0, 12, "ISBN-004", "s2", "True Crime Hub", 4.9));
        
        allBooks.add(new Book("5", "Inkbound", "J.R. Faulkner", Arrays.asList("Fantasy"), 
                "Ancient books open portals.", 
                R.drawable.inkboundchroniclesofthelostlibrary, 1200.0, 31, "ISBN-005", "s1", "Savanna Lit", 4.6));
        
        allBooks.add(new Book("6", "Startup Savage", "Nicole Vega", Arrays.asList("Business & Economics"), 
                "Honest guide to startups.", 
                R.drawable.startupsavage, 1800.0, 9, "ISBN-006", "s2", "Global Reads", 4.4));

        allBooks.add(new Book("7", "African History 101", "Dr. K. Omari", Arrays.asList("History", "Academic & TVET Study"), 
                "Comprehensive guide to African political history.", 
                R.drawable.ic_menu_book, 1400.0, 22, "ISBN-007", "s1", "Savanna Lit", 4.8));
    }

    private void filterSearch(String query) {
        List<Book> filtered = new ArrayList<>();
        for (Book b : allBooks) {
            if (b.getTitle().toLowerCase().contains(query.toLowerCase()) || 
                b.getAuthor().toLowerCase().contains(query.toLowerCase())) {
                filtered.add(b);
            }
        }
        bookAdapter.updateList(filtered);
    }

    private void filterBooksByCategory(String category) {
        if (category.equals("All")) {
            bookAdapter.updateList(allBooks);
        } else {
            List<Book> filtered = new ArrayList<>();
            for (Book b : allBooks) {
                if (b.getGenres().contains(category)) {
                    filtered.add(b);
                }
            }
            bookAdapter.updateList(filtered);
        }
    }
}
