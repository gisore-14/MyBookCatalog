package com.example.mybookcatalog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CategorySectionAdapter extends RecyclerView.Adapter<CategorySectionAdapter.SectionViewHolder> {

    private List<String> categories;
    private Map<String, List<Book>> booksByCategory;

    public CategorySectionAdapter(List<String> categories, Map<String, List<Book>> booksByCategory) {
        this.categories = categories;
        this.booksByCategory = booksByCategory;
    }

    @NonNull
    @Override
    public SectionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_category_section, parent, false);
        return new SectionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SectionViewHolder holder, int position) {
        String category = categories.get(position);
        holder.tvTitle.setText(category);
        
        List<Book> books = booksByCategory.get(category);
        if (books != null) {
            BookAdapter bookAdapter = new BookAdapter(books);
            holder.rvBooks.setLayoutManager(new LinearLayoutManager(holder.itemView.getContext(), LinearLayoutManager.HORIZONTAL, false));
            holder.rvBooks.setAdapter(bookAdapter);
        }
    }

    @Override
    public int getItemCount() {
        return categories.size();
    }

    static class SectionViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle;
        RecyclerView rvBooks;

        public SectionViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvCategoryTitle);
            rvBooks = itemView.findViewById(R.id.rvCategoryBooks);
        }
    }
}
