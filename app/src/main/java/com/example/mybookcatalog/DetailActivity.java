package com.example.mybookcatalog;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RatingBar;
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
    }

    private void setupViews() {
        ImageView ivCover = findViewById(R.id.detailBookCover);
        TextView tvTitle = findViewById(R.id.detailBookTitle);
        TextView tvAuthor = findViewById(R.id.detailBookAuthor);
        ChipGroup cgGenres = findViewById(R.id.genreChipGroup);
        TextView tvIsbn = findViewById(R.id.detailBookIsbn);
        TextView tvPrice = findViewById(R.id.detailBookPrice);
        TextView tvStock = findViewById(R.id.detailBookStock);
        TextView tvSeller = findViewById(R.id.detailBookSeller);
        TextView tvDescription = findViewById(R.id.detailBookDescription);
        TextView tvAvgRating = findViewById(R.id.tvAverageRating);
        
        RecyclerView rvReviews = findViewById(R.id.rvReviews);
        RatingBar rbReviewInput = findViewById(R.id.reviewRatingBar);
        EditText etReviewComment = findViewById(R.id.etReviewComment);
        MaterialButton btnSubmitReview = findViewById(R.id.btnSubmitReview);
        
        ImageButton btnWishlist = findViewById(R.id.btnWishlist);
        MaterialButton btnAddToCart = findViewById(R.id.btnAddToCart);
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // 1. Identity & Canvas
        if (currentBook.getCoverImageUrl() != null && !currentBook.getCoverImageUrl().isEmpty()) {
            Glide.with(this).load(currentBook.getCoverImageUrl()).into(ivCover);
        } else {
            ivCover.setImageResource(currentBook.getCoverImageResId() != 0 ? currentBook.getCoverImageResId() : R.drawable.ic_menu_book);
        }

        tvTitle.setText(currentBook.getTitle());
        tvAuthor.setText("by " + currentBook.getAuthor());
        
        for (String genre : currentBook.getGenres()) {
            Chip chip = new Chip(this);
            chip.setText(genre);
            chip.setChipBackgroundColorResource(R.color.paper_cream);
            chip.setTextColor(getResources().getColor(R.color.walnut_brown));
            cgGenres.addView(chip);
        }
        
        tvIsbn.setText("ISBN: " + currentBook.getIsbn());

        // 2. Marketplace Info
        tvPrice.setText(currentBook.getFormattedPrice());
        tvStock.setText("● " + currentBook.getStock() + " units in stock");
        tvSeller.setText(currentBook.getSellerName());
        
        findViewById(R.id.btnVisitStore).setOnClickListener(v -> 
            Toast.makeText(this, "Visiting " + currentBook.getSellerName() + "'s Storefront", Toast.LENGTH_SHORT).show()
        );

        // 3. Description & Reviews
        tvDescription.setText(currentBook.getDescription());
        tvAvgRating.setText(String.format("%.1f ★", currentBook.getAverageRating()));

        rvReviews.setLayoutManager(new LinearLayoutManager(this));
        reviewAdapter = new ReviewAdapter(reviews);
        rvReviews.setAdapter(reviewAdapter);

        btnSubmitReview.setOnClickListener(v -> {
            String comment = etReviewComment.getText().toString();
            float rating = rbReviewInput.getRating();
            if (!comment.isEmpty()) {
                Review newReview = new Review("r" + System.currentTimeMillis(), currentBook.getId(), "u1", "Verified Buyer", rating, comment, System.currentTimeMillis());
                reviews.add(0, newReview);
                reviewAdapter.notifyItemInserted(0);
                etReviewComment.setText("");
                rbReviewInput.setRating(0);
                Toast.makeText(this, "Review submitted!", Toast.LENGTH_SHORT).show();
            }
        });

        // 4. Sticky Bottom Actions
        isWishlisted = WishlistManager.getInstance().isInWishlist(currentBook.getId());
        updateWishlistIcon(btnWishlist);

        btnWishlist.setOnClickListener(v -> {
            WishlistManager.getInstance().toggleWishlist(currentBook.getId());
            isWishlisted = !isWishlisted;
            updateWishlistIcon(btnWishlist);
            Toast.makeText(this, isWishlisted ? "Added to Wishlist" : "Removed from Wishlist", Toast.LENGTH_SHORT).show();
        });

        btnAddToCart.setOnClickListener(v -> {
            CartManager.getInstance().addToCart(currentBook, 1);
            Toast.makeText(this, "Added to Cart!", Toast.LENGTH_SHORT).show();
        });
    }

    private void updateWishlistIcon(ImageButton btn) {
        btn.setImageResource(isWishlisted ? android.R.drawable.btn_star_big_on : R.drawable.ic_heart_outline);
    }

    private void loadReviews() {
        // Dummy reviews
        reviews.add(new Review("1", currentBook.getId(), "u2", "Alice M.", 5.0f, "Absolutely brilliant! The cover is even more beautiful in person.", System.currentTimeMillis()));
        reviews.add(new Review("2", currentBook.getId(), "u3", "Kevin K.", 4.0f, "Great read. The seller delivered it in perfect condition.", System.currentTimeMillis()));
        reviewAdapter.notifyDataSetChanged();
    }
}
