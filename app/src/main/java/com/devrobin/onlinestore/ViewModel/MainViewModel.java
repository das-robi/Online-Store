package com.devrobin.onlinestore.ViewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.devrobin.onlinestore.Model.BannerModel;
import com.devrobin.onlinestore.Model.CategoryModel;
import com.devrobin.onlinestore.Model.PopularItemModel;
import com.devrobin.onlinestore.Repositories.MainRepository;

import java.util.ArrayList;

public class MainViewModel extends ViewModel {

    private MainRepository mainRepository = new MainRepository();

    public LiveData<ArrayList<CategoryModel>> loadAllCate(){
       return mainRepository.allCategory();
    }

    public LiveData<ArrayList<BannerModel>> loadAllBanner(){
        return mainRepository.loadBanners();
    }

    public LiveData<ArrayList<PopularItemModel>> loadPopularItems(){
        return mainRepository.loadPopularItem();
    }

}
