package com.example.mybookcatalog;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import java.util.ArrayList;
import java.util.List;

public class DetailActivity extends AppCompatActivity {

    private Book currentBook;
    private List<Review> reviews = new ArrayList<>();
    private ReviewAdapter reviewAdapter;
    private boolean isWishlisted = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        currentBook = (Book) getIntent().getSerializableExtra("selected_book");
        if (currentBook == null) {
            finish();
            return;
        }

        setupViews();
        loadReviews();
        loadRelatedBooks();
    }

    private void setupViews() {
        ImageView ivCover = findViewById(R.id.detailBookCover);
        TextView tvTitle = findViewById(R.id.detailBookTitle);
        TextView tvSubtitle = findViewById(R.id.detailBookSubtitle);
        TextView tvAuthor = findViewById(R.id.detailBookAuthor);
        TextView tvAvgRating = findViewById(R.id.tvAvgRating);
        TextView tvRatingCount = findViewById(R.id.tvRatingCount);
        TextView tvAvailability = findViewById(R.id.tvAvailabilityStatus);
        TextView tvStock = findViewById(R.id.tvStockCopies);
        TextView tvDescription = findViewById(R.id.detailBookDescription);
        TextView tvLearning = findViewById(R.id.tvLearningObjectives);
        TextView tvIsbn = findViewById(R.id.tvDetailIsbn);
        TextView tvPublisher = findViewById(R.id.tvDetailPublisher);
        TextView tvDate = findViewById(R.id.tvDetailDate);
        TextView tvFormat = findViewById(R.id.tvDetailFormat);
        TextView tvPages = findViewById(R.id.tvDetailPages);
        TextView tvLanguage = findViewById(R.id.tvDetailLanguage);
        TextView tvShelf = findViewById(R.id.tvShelfLocation);
        TextView tvAuthorBio = findViewById(R.id.tvAuthorBio);
        ChipGroup cgGenres = findViewById(R.id.genreChipGroup);
        
        RecyclerView rvReviews = findViewById(R.id.rvReviews);
        ImageButton btnWishlist = findViewById(R.id.btnWishlist);
        MaterialButton btnBorrow = findViewById(R.id.btnBorrow);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        findViewById(R.id.btnShare).setOnClickListener(v -> Toast.makeText(this, "Sharing " + currentBook.getTitle(), Toast.LENGTH_SHORT).show());
        findViewById(R.id.btnWriteReview).setOnClickListener(v -> Toast.makeText(this, "Opening Review Editor", Toast.LENGTH_SHORT).show());

        // Bind Data
        if (currentBook.getCoverImageResId() != 0) {
            ivCover.setImageResource(currentBook.getCoverImageResId());
        } else {
            ivCover.setImageResource(R.drawable.ic_menu_book);
        }

        tvTitle.setText(currentBook.getTitle());
        if (currentBook.getSubtitle() != null && !currentBook.getSubtitle().isEmpty()) {
            tvSubtitle.setVisibility(View.VISIBLE);
            tvSubtitle.setText(currentBook.getSubtitle());
        }
        tvAuthor.setText("by " + currentBook.getAuthor());
        tvAvgRating.setText(String.format("⭐ %.1f/5", currentBook.getAverageRating()));
        tvRatingCount.setText("(" + currentBook.getRatingCount() + " ratings)");
        tvAvailability.setText(currentBook.getAvailabilityStatus());
        tvStock.setText(currentBook.getStock() + " copies available");
        tvDescription.setText(currentBook.getDescription());
        
        if (currentBook.getLearningObjectives() != null && !currentBook.getLearningObjectives().isEmpty()) {
            findViewById(R.id.labelLearningObjectives).setVisibility(View.VISIBLE);
            tvLearning.setVisibility(View.VISIBLE);
            tvLearning.setText(currentBook.getLearningObjectives());
        }

        tvIsbn.setText(currentBook.getIsbn());
        tvPublisher.setText(currentBook.getPublisher());
        tvDate.setText(currentBook.getPublishDate());
        tvFormat.setText(currentBook.getFormat());
        tvPages.setText(String.valueOf(currentBook.getPages()));
        tvLanguage.setText(currentBook.getLanguage());
        tvShelf.setText(currentBook.getShelfLocation());
        tvAuthorBio.setText(currentBook.getAuthorBio());

        for (String genre : currentBook.getGenres()) {
            Chip chip = new Chip(this);
            chip.setText(genre);
            chip.setChipBackgroundColorResource(R.color.paper_cream);
            chip.setTextColor(getResources().getColor(R.color.walnut_brown));
            cgGenres.addView(chip);
        }

        // Reviews
        rvReviews.setLayoutManager(new LinearLayoutManager(this));
        reviewAdapter = new ReviewAdapter(reviews);
        rvReviews.setAdapter(reviewAdapter);

        // Wishlist
        isWishlisted = WishlistManager.getInstance().isInWishlist(currentBook.getId());
        updateWishlistIcon(btnWishlist);
        btnWishlist.setOnClickListener(v -> {
            WishlistManager.getInstance().toggleWishlist(currentBook.getId());
            isWishlisted = !isWishlisted;
            updateWishlistIcon(btnWishlist);
        });

        btnBorrow.setOnClickListener(v -> Toast.makeText(this, "Requesting to borrow " + currentBook.getTitle(), Toast.LENGTH_SHORT).show());
    }

    private void updateWishlistIcon(ImageButton btn) {
        btn.setImageResource(isWishlisted ? android.R.drawable.btn_star_big_on : R.drawable.ic_heart_outline);
    }

    private void loadReviews() {
        reviews.add(new Review("1", currentBook.getId(), "u1", "Sarah W.", 5.0f, "A must-read! Changed my perspective completely.", System.currentTimeMillis()));
        reviews.add(new Review("2", currentBook.getId(), "u2", "John D.", 4.0f, "Very detailed and informative. Highly recommended for students.", System.currentTimeMillis()));
    }

    private void loadRelatedBooks() {
        RecyclerView rvRelated = findViewById(R.id.rvRelatedBooks);
        rvRelated.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        // Using a few dummy books for related section
        List<Book> related = new ArrayList<>();
        related.add(new Book("Quantum Physics", "Dr. Niels", R.drawable.naturaltechnology));
        related.add(new Book("Modern Science", "Prof. Hawking", R.drawable.quantummirage));
        rvRelated.setAdapter(new BookAdapter(related));
    }
}
