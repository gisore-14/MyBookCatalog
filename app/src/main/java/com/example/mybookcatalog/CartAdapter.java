package com.example.mybookcatalog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.ArrayList;
import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.ItemViewHolder> {

    private List<OrderItem> items = new ArrayList<>();
    private OnCartChangeListener listener;

    public interface OnCartChangeListener {
        void onCartChanged();
    }

    public CartAdapter(OnCartChangeListener listener) {
        this.listener = listener;
        refreshData();
    }

    public void refreshData() {
        items.clear();
        items.addAll(CartManager.getInstance().getCartItems());
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_cart_product, parent, false);
        return new ItemViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemViewHolder holder, int position) {
        OrderItem orderItem = items.get(position);
        holder.bind(orderItem);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    class ItemViewHolder extends RecyclerView.ViewHolder {
        CheckBox cbProductSelect;
        ImageView ivThumb;
        TextView tvTitle, tvAuthor, tvPrice, tvQuantity;
        ImageButton btnMinus, btnPlus, btnRemove;

        public ItemViewHolder(@NonNull View itemView) {
            super(itemView);
            cbProductSelect = itemView.findViewById(R.id.cbProductSelect);
            ivThumb = itemView.findViewById(R.id.ivCartProductThumb);
            tvTitle = itemView.findViewById(R.id.tvCartProductTitle);
            tvAuthor = itemView.findViewById(R.id.tvCartProductAuthor);
            tvPrice = itemView.findViewById(R.id.tvCartProductPrice);
            tvQuantity = itemView.findViewById(R.id.tvQuantity);
            btnMinus = itemView.findViewById(R.id.btnMinus);
            btnPlus = itemView.findViewById(R.id.btnPlus);
            btnRemove = itemView.findViewById(R.id.btnRemoveItem);
        }

        void bind(OrderItem item) {
            tvTitle.setText(item.getBookTitle());
            tvAuthor.setText(item.getBookAuthor());
            tvPrice.setText(item.getFormattedPrice());
            tvQuantity.setText(String.valueOf(item.getQuantity()));
            cbProductSelect.setChecked(item.isSelected());

            if (item.getImageUrl() != null && !item.getImageUrl().isEmpty()) {
                Glide.with(itemView.getContext()).load(item.getImageUrl()).into(ivThumb);
            } else if (item.getImageResId() != 0) {
                ivThumb.setImageResource(item.getImageResId());
            }

            cbProductSelect.setOnClickListener(v -> {
                item.setSelected(cbProductSelect.isChecked());
                if (listener != null) listener.onCartChanged();
            });

            btnPlus.setOnClickListener(v -> {
                item.setQuantity(item.getQuantity() + 1);
                tvQuantity.setText(String.valueOf(item.getQuantity()));
                if (listener != null) listener.onCartChanged();
            });

            btnMinus.setOnClickListener(v -> {
                if (item.getQuantity() > 1) {
                    item.setQuantity(item.getQuantity() - 1);
                    tvQuantity.setText(String.valueOf(item.getQuantity()));
                    if (listener != null) listener.onCartChanged();
                }
            });

            btnRemove.setOnClickListener(v -> {
                CartManager.getInstance().removeItem(item.getBookId());
                refreshData();
                if (listener != null) listener.onCartChanged();
            });
        }
    }
}
