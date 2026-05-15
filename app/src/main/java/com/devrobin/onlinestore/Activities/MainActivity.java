package com.devrobin.onlinestore.Activities;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.MarginPageTransformer;

import com.devrobin.onlinestore.Adapters.BannerAdapter;
import com.devrobin.onlinestore.Adapters.CategoryAdapter;
import com.devrobin.onlinestore.Adapters.PopularItemAdapter;
import com.devrobin.onlinestore.Model.BannerModel;
import com.devrobin.onlinestore.Model.CategoryModel;
import com.devrobin.onlinestore.Model.PopularItemModel;
import com.devrobin.onlinestore.R;
import com.devrobin.onlinestore.ViewModel.MainViewModel;
import com.devrobin.onlinestore.databinding.ActivityMainBinding;
import com.ismaeldivita.chipnavigation.ChipNavigationBar;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding mainBinding;
    private CategoryAdapter categoryAdapter;
    private MainViewModel mainViewModel;
    private CategoryModel categoryModel;
    private BannerAdapter bannerAdapter;
    private PopularItemAdapter popularAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        mainBinding = ActivityMainBinding.inflate(LayoutInflater.from(getApplicationContext()));
        setContentView(mainBinding.getRoot());

        mainViewModel = new MainViewModel();

        initCategories();
        initBanners();
        initPopularItems();
        initBottomNavigation();
    }

    private void initCategories() {

        mainBinding.progressBar.setVisibility(View.VISIBLE);

        mainViewModel.loadAllCate().observe(MainActivity.this, new Observer<ArrayList<CategoryModel>>() {
            @Override
            public void onChanged(ArrayList<CategoryModel> categoryModels) {



                mainBinding.cateRecy.setLayoutManager(new LinearLayoutManager
                        (MainActivity.this, LinearLayoutManager.HORIZONTAL, false));
                categoryAdapter = new CategoryAdapter(getApplicationContext(), categoryModels);
                mainBinding.cateRecy.setAdapter(categoryAdapter);

                mainBinding.cateRecy.setNestedScrollingEnabled(true);

                mainBinding.progressBar.setVisibility(View.GONE);

                Log.d("Tag", "its working");

            }
        });

    }

    public void Banners(ArrayList<BannerModel> bannerModels){

        bannerAdapter = new BannerAdapter(bannerModels, mainBinding.viewPagerBanner);
        mainBinding.viewPagerBanner.setAdapter(bannerAdapter);
        mainBinding.viewPagerBanner.setClipToPadding(false);
        mainBinding.viewPagerBanner.setClipChildren(false);
        mainBinding.viewPagerBanner.setOffscreenPageLimit(3);
        mainBinding.viewPagerBanner.getChildAt(0).setOverScrollMode(RecyclerView.OVER_SCROLL_ALWAYS);

        CompositePageTransformer compositePageTransformer = new CompositePageTransformer();
        compositePageTransformer.addTransformer(new MarginPageTransformer(40));

        mainBinding.viewPagerBanner.setPageTransformer(compositePageTransformer);

    }

    public void initBanners(){
        mainBinding.progressBarBanner.setVisibility(View.VISIBLE);

        mainViewModel.loadAllBanner().observe(MainActivity.this, new Observer<ArrayList<BannerModel>>() {
            @Override
            public void onChanged(ArrayList<BannerModel> bannerModels) {

                if (bannerModels != null && !bannerModels.isEmpty()){
                    Banners(bannerModels);
                    mainBinding.progressBarBanner.setVisibility(View.GONE);
                }

            }
        });
    }



    private void initPopularItems() {

        mainBinding.progressBarPopular.setVisibility(View.VISIBLE);

        mainViewModel.loadPopularItems().observe(this, new Observer<ArrayList<PopularItemModel>>() {
            @Override
            public void onChanged(ArrayList<PopularItemModel> popularItemModels) {

                if (popularItemModels != null){

                    popularAdapter = new PopularItemAdapter(getApplicationContext(), popularItemModels);

                    mainBinding.popularItemsRecy.setLayoutManager(new LinearLayoutManager
                            (getApplicationContext(), LinearLayoutManager.HORIZONTAL, false));

                    mainBinding.popularItemsRecy.setAdapter(popularAdapter);
                    mainBinding.popularItemsRecy.setNestedScrollingEnabled(true);

                    mainBinding.progressBarPopular.setVisibility(View.GONE);
                }

                mainViewModel.loadPopularItems();
            }
        });

    }

    public void initBottomNavigation(){

        mainBinding.bottomNav.setItemSelected(R.id.home, true);
        mainBinding.bottomNav.setOnItemSelectedListener(new ChipNavigationBar.OnItemSelectedListener() {
            @Override
            public void onItemSelected(int i) {

                if (i == R.id.home){

                }

            }
        });

    }
}