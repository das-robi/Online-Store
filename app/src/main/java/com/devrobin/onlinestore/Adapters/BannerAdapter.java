package com.devrobin.onlinestore.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.bumptech.glide.Glide;
import com.devrobin.onlinestore.Model.BannerModel;
import com.devrobin.onlinestore.R;

import java.util.ArrayList;

public class BannerAdapter extends RecyclerView.Adapter<BannerAdapter.BannerViewHolder> {

    private Context context;
    private ArrayList<BannerModel> bannerItems;
    private ViewPager2 viewPager2;

    private Runnable runnable = new Runnable() {
        @Override
        public void run() {
            bannerItems.addAll(bannerItems);
            notifyDataSetChanged();
        }
    };

    public BannerAdapter(ArrayList<BannerModel> bannerItems, ViewPager2 viewPager2) {
        this.bannerItems = bannerItems;
        this.viewPager2 = viewPager2;
    }

    @NonNull
    @Override
    public BannerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        context = parent.getContext();

        return new BannerViewHolder(LayoutInflater.from(context).inflate(R.layout.banner_viewholder, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull BannerViewHolder holder, int position) {

        holder.setImage(bannerItems.get(position));

        if (position == bannerItems.size()-2){
            viewPager2.post(runnable);
        }

    }

    @Override
    public int getItemCount() {
        return bannerItems.size();
    }


    class BannerViewHolder extends RecyclerView.ViewHolder{
        private ImageView imageView;
        public BannerViewHolder(@NonNull View itemView) {
            super(itemView);

            imageView = itemView.findViewById(R.id.imgBanner);
        }

        void setImage(BannerModel bannerModel){
            Glide.with(context)
                    .load(bannerModel.getUrl())
                    .into(imageView);
        }
    }
}
