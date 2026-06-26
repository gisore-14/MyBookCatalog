package com.example.mybookcatalog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class SellerStockAdapter extends RecyclerView.Adapter<SellerStockAdapter.StockViewHolder> {

    private List<Book> bookList;

    public SellerStockAdapter(List<Book> bookList) {
        this.bookList = bookList;
    }

    @NonNull
    @Override
    public StockViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_seller_stock, parent, false);
        return new StockViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StockViewHolder holder, int position) {
        Book book = bookList.get(position);
        holder.tvItemName.setText(book.getTitle());
        holder.tvQuantity.setText(book.getStock() + " Units");
        holder.tvPrice.setText(book.getFormattedPrice());
    }

    @Override
    public int getItemCount() {
        return bookList.size();
    }

    static class StockViewHolder extends RecyclerView.ViewHolder {
        TextView tvItemName, tvQuantity, tvPrice;

        public StockViewHolder(@NonNull View itemView) {
            super(itemView);
            tvItemName = itemView.findViewById(R.id.tvStockItemName);
            tvQuantity = itemView.findViewById(R.id.tvStockQuantity);
            tvPrice = itemView.findViewById(R.id.tvStockPrice);
        }
    }
}
