package com.devrobin.onlinestore.Repositories;

import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.devrobin.onlinestore.Model.BannerModel;
import com.devrobin.onlinestore.Model.CategoryModel;
import com.devrobin.onlinestore.Model.PopularItemModel;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class MainRepository {

    private final FirebaseDatabase db = FirebaseDatabase.getInstance();

    public LiveData<ArrayList<CategoryModel>> allCategory(){

        MutableLiveData<ArrayList<CategoryModel>> listData = new MutableLiveData<>();

        DatabaseReference dbReference = db.getReference("Category");

        dbReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                ArrayList<CategoryModel> list = new ArrayList<>();

                for (DataSnapshot dataSnapshot : snapshot.getChildren()){

                    CategoryModel category = dataSnapshot.getValue(CategoryModel.class);
                    list.add(category);

                    Log.d("Tag", category.getTitle());
                }

                listData.setValue(list);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

        return listData;
    }

    public LiveData<ArrayList<BannerModel>> loadBanners(){

        MutableLiveData<ArrayList<BannerModel>> bannerItems = new MutableLiveData<>();
        DatabaseReference dbReference = db.getReference("Banner");

        dbReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                ArrayList<BannerModel> bannerItem = new ArrayList<>();

                for (DataSnapshot dataSnapshot : snapshot.getChildren()){
                    BannerModel bannerModel = dataSnapshot.getValue(BannerModel.class);

                    bannerItem.add(bannerModel);
                    Log.d("Banner", "Banner work perfectly");
                }

                bannerItems.setValue(bannerItem);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

        return bannerItems;
    }


    public LiveData<ArrayList<PopularItemModel>> loadPopularItem(){

        MutableLiveData<ArrayList<PopularItemModel>> popularItems = new MutableLiveData<>();

        DatabaseReference dbReferences = db.getReference("Items");

        dbReferences.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                ArrayList<PopularItemModel> popularItem = new ArrayList<>();

                for (DataSnapshot dataSnapshot : snapshot.getChildren()){
                    PopularItemModel popularList = dataSnapshot.getValue(PopularItemModel.class);
                    popularItem.add(popularList);
                }
                popularItems.setValue(popularItem);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

        return popularItems;
    }

}
