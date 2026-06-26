package com.example.mybookcatalog;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;

public class CartActivity extends AppCompatActivity implements CartAdapter.OnCartChangeListener {

    private RecyclerView rvCartItems;
    private CartAdapter adapter;
    private TextView tvCartTotal;
    private CheckBox cbSelectAll;
    private MaterialButton btnProceedCheckout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        Toolbar toolbar = findViewById(R.id.cartToolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        rvCartItems = findViewById(R.id.rvCartItems);
        tvCartTotal = findViewById(R.id.tvCartTotal);
        cbSelectAll = findViewById(R.id.cbSelectAll);
        btnProceedCheckout = findViewById(R.id.btnProceedCheckout);

        rvCartItems.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CartAdapter(this);
        rvCartItems.setAdapter(adapter);

        cbSelectAll.setOnClickListener(v -> {
            CartManager.getInstance().setAllSelected(cbSelectAll.isChecked());
            adapter.refreshData();
            updateSummary();
        });

        btnProceedCheckout.setOnClickListener(v -> {
            double total = CartManager.getInstance().getSelectedTotal();
            if (total > 0) {
                Toast.makeText(this, "Order for KSh " + total + " placed successfully!", Toast.LENGTH_LONG).show();
                CartManager.getInstance().clearCart();
                finish();
            } else {
                Toast.makeText(this, "Please select items to checkout", Toast.LENGTH_SHORT).show();
            }
        });

        updateSummary();
    }

    @Override
    public void onCartChanged() {
        updateSummary();
        
        // Update "Select All" checkbox state
        boolean allSelected = true;
        for (OrderItem item : CartManager.getInstance().getCartItems()) {
            if (!item.isSelected()) {
                allSelected = false;
                break;
            }
        }
        cbSelectAll.setChecked(allSelected && !CartManager.getInstance().getCartItems().isEmpty());
    }

    private void updateSummary() {
        double total = CartManager.getInstance().getSelectedTotal();
        tvCartTotal.setText(String.format("Total: KSh %,.2f", total));
        
        if (CartManager.getInstance().getCartItems().isEmpty()) {
            // In a real app, show an empty state view
            tvCartTotal.setText("Total: KSh 0.00");
        }
    }
}
