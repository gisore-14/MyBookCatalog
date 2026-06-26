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
import java.util.Map;

public class CartAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int TYPE_HEADER = 0;
    private static final int TYPE_ITEM = 1;

    private List<Object> items = new ArrayList<>();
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
        Map<String, List<OrderItem>> grouped = CartManager.getInstance().getGroupedCartItems();
        for (Map.Entry<String, List<OrderItem>> entry : grouped.entrySet()) {
            items.add(entry.getKey()); // Header (String)
            items.addAll(entry.getValue()); // Items (OrderItem)
        }
        notifyDataSetChanged();
    }

    @Override
    public int getItemViewType(int position) {
        return items.get(position) instanceof String ? TYPE_HEADER : TYPE_ITEM;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == TYPE_HEADER) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_cart_seller_header, parent, false);
            return new HeaderViewHolder(view);
        } else {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_cart_product, parent, false);
            return new ItemViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof HeaderViewHolder) {
            String sellerName = (String) items.get(position);
            ((HeaderViewHolder) holder).bind(sellerName);
        } else {
            OrderItem orderItem = (OrderItem) items.get(position);
            ((ItemViewHolder) holder).bind(orderItem);
        }
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    class HeaderViewHolder extends RecyclerView.ViewHolder {
        TextView tvSellerName;
        CheckBox cbSellerSelect;

        public HeaderViewHolder(@NonNull View itemView) {
            super(itemView);
            tvSellerName = itemView.findViewById(R.id.tvSellerName);
            cbSellerSelect = itemView.findViewById(R.id.cbSellerSelect);
        }

        void bind(String sellerName) {
            tvSellerName.setText("Seller: " + sellerName);
            
            // Check if all items for this seller are selected
            boolean allSelected = true;
            for (OrderItem item : CartManager.getInstance().getCartItems()) {
                if (item.getSellerName().equals(sellerName) && !item.isSelected()) {
                    allSelected = false;
                    break;
                }
            }
            cbSellerSelect.setChecked(allSelected);

            cbSellerSelect.setOnClickListener(v -> {
                CartManager.getInstance().setSellerSelected(sellerName, cbSellerSelect.isChecked());
                refreshData();
                if (listener != null) listener.onCartChanged();
            });
        }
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
                refreshData(); // Re-render headers to update their checkbox state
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
