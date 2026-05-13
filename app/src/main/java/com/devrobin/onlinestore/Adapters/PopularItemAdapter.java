package com.devrobin.onlinestore.Adapters;

import android.content.Context;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.CenterInside;
import com.bumptech.glide.request.RequestOptions;
import com.devrobin.onlinestore.Model.PopularItemModel;
import com.devrobin.onlinestore.databinding.PopularItemviewholderBinding;

import java.util.ArrayList;

public class PopularItemAdapter extends RecyclerView.Adapter<PopularItemAdapter.ItemsViewHOlder> {

    private Context context;
    private ArrayList<PopularItemModel> popularItems;

    public PopularItemAdapter(Context context, ArrayList<PopularItemModel> popularItems) {
        this.context = context;
        this.popularItems = popularItems;
    }

    @NonNull
    @Override
    public ItemsViewHOlder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        PopularItemviewholderBinding viewHolder = PopularItemviewholderBinding.inflate
                (LayoutInflater.from(parent.getContext()), parent, false);

        return new ItemsViewHOlder(viewHolder);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemsViewHOlder holder, int position) {

        holder.itemBinding.itemTitile.setText(popularItems.get(position).getTitle());
        holder.itemBinding.newPrice.setText("$" + popularItems.get(position).getPrice());
        holder.itemBinding.ratingText.setText("(" + popularItems.get(position).getRating() + ")");
        holder.itemBinding.oldPrice.setText("$" + popularItems.get(position).getOldPrice());
        holder.itemBinding.offText.setText(popularItems.get(position).getOffPercent());
        holder.itemBinding.oldPrice.setPaintFlags(holder.itemBinding.oldPrice.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);

        Glide.with(context)
                .load(popularItems.get(position).getPicUrl().get(0))
                .apply(new RequestOptions().transform(new CenterInside()))
                .into(holder.itemBinding.itemImg);

    }

    @Override
    public int getItemCount() {
        return popularItems.size();
    }

    class ItemsViewHOlder extends RecyclerView.ViewHolder{

        PopularItemviewholderBinding itemBinding;

        public ItemsViewHOlder(@NonNull PopularItemviewholderBinding itemBinding) {
            super(itemBinding.getRoot());
            this.itemBinding = itemBinding;
        }
    }
}
