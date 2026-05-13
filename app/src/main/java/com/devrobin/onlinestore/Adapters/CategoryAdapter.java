package com.devrobin.onlinestore.Adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.devrobin.onlinestore.Model.CategoryModel;
import com.devrobin.onlinestore.R;
import com.devrobin.onlinestore.databinding.CategoryViewholderBinding;

import java.util.ArrayList;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder> {

    private Context context;
    private ArrayList<CategoryModel> catList;
    private int selectItemPosition = 0;
    private int lastSelectedItem = -1;


    public CategoryAdapter(Context context, ArrayList<CategoryModel> catList) {
        this.catList = catList;
        this.context = context;
    }

    @NonNull
    @Override
    public CategoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        CategoryViewholderBinding view = CategoryViewholderBinding.inflate(LayoutInflater.from(parent.getContext()));

        return new CategoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CategoryViewHolder holder, @SuppressLint("RecyclerView") int position) {

        holder.viewholderBinding.cateName.setText(catList.get(position).getTitle());

        holder.viewholderBinding.getRoot().setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                lastSelectedItem = selectItemPosition;
                selectItemPosition = position;

                notifyItemChanged(selectItemPosition);
                notifyItemChanged(lastSelectedItem);

            }
        });

        if (selectItemPosition == position){
            holder.viewholderBinding.cateName.setBackgroundResource(R.drawable.purple_bg);
            holder.viewholderBinding.cateName.setTextColor(context.getResources().getColor(R.color.white));
        }
        else {
            holder.viewholderBinding.cateName.setBackgroundResource(R.drawable.cat_items_bg);
            holder.viewholderBinding.cateName.setTextColor(context.getResources().getColor(R.color.black));
        }

    }

    @Override
    public int getItemCount() {
        return catList.size();
    }


    class CategoryViewHolder extends RecyclerView.ViewHolder{

        CategoryViewholderBinding viewholderBinding;

        public CategoryViewHolder(@NonNull CategoryViewholderBinding viewholderBinding) {
            super(viewholderBinding.getRoot());

            this.viewholderBinding = viewholderBinding;
        }
    }

}
