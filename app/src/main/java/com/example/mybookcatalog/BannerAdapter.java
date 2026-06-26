package com.example.mybookcatalog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.google.android.material.button.MaterialButton;
import java.util.List;

public class BannerAdapter extends RecyclerView.Adapter<BannerAdapter.BannerViewHolder> {

    private List<Banner> banners;
    private OnBannerClickListener listener;

    public interface OnBannerClickListener {
        void onShopNowClick();
    }

    public BannerAdapter(List<Banner> banners, OnBannerClickListener listener) {
        this.banners = banners;
        this.listener = listener;
    }

    @NonNull
    @Override
    public BannerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_banner, parent, false);
        return new BannerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BannerViewHolder holder, int position) {
        Banner banner = banners.get(position);
        holder.title.setText(banner.getTitle());
        holder.subtitle.setText(banner.getSubtitle());

        if (banner.getImageResId() != 0) {
            holder.image.setImageResource(banner.getImageResId());
        } else if (banner.getImageUrl() != null) {
            Glide.with(holder.itemView.getContext())
                    .load(banner.getImageUrl())
                    .centerCrop()
                    .into(holder.image);
        }

        holder.btnShopNow.setOnClickListener(v -> {
            if (listener != null) {
                listener.onShopNowClick();
            }
        });
    }

    @Override
    public int getItemCount() {
        return banners.size();
    }

    static class BannerViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView title, subtitle;
        MaterialButton btnShopNow;

        public BannerViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.bannerImage);
            title = itemView.findViewById(R.id.bannerTitle);
            subtitle = itemView.findViewById(R.id.bannerSubtitle);
            btnShopNow = itemView.findViewById(R.id.bannerButton);
        }
    }
}
