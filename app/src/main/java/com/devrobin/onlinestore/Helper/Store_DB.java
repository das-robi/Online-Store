package com.devrobin.onlinestore.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Environment;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;

import com.devrobin.onlinestore.Model.PopularItemModel;
import com.google.gson.Gson;

import org.w3c.dom.Text;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class Store_DB {

    private SharedPreferences sharedPreferences;
    private String DEFAULT_APP_IMAGEDATA_DIRECTORY;
    private String lastImagePath = null;

    public Store_DB(Context context) {
        sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
    }


    /** Check if external Storage is writeable or not
     * if writable its return true if not then it will return false
     */
    public boolean isExternalStorageWritable(){
        return Environment.MEDIA_MOUNTED.equals(Environment.getExternalStorageState());
    }

    /** Chek if external Storage is readable or not
     * if yes its return true or if not then it will return false
     */
    public boolean isExternalStorageReadable(){
        String state = Environment.getExternalStorageState();

        return Environment.MEDIA_MOUNTED.equals(state) || Environment.MEDIA_MOUNTED_READ_ONLY.equals(state);
    }

    /** Decode The Bitmap from "path"
     * return Bitmap from path*/
    public Bitmap getImage(String path){

        Bitmap bitmapPath = null;
        try {
            bitmapPath = BitmapFactory.decodeFile(path);
        }
        catch (Exception e){
            e.printStackTrace();
        }

        return bitmapPath;
    }

    /**
     * Returns the String path of the last saved Image path
     * and return last saved Image path
     */
    public String getSaveImagePath(){
        return lastImagePath;
    }

    /**
     * Save the bitmap into a NewFolder
     * folder name, image name, bitmap
     */
    public String putImages(String folderName, String imageName, Bitmap bitmap){

        if (folderName == null || imageName == null || bitmap == null){
            return null;
        }

        this.DEFAULT_APP_IMAGEDATA_DIRECTORY = folderName;
        String imgFullPath = setUpFullImagePath(imageName);

        if (!imgFullPath.equals("")){
            lastImagePath = imgFullPath;
            saveBitmap(imgFullPath, bitmap);
        }

        return imgFullPath;
    }


    /** Save the Bitmap
     *
     */
    public Boolean putImageFullPath(String mFullPath, Bitmap bitmap){
        return !(mFullPath == null || bitmap == null) && saveBitmap(mFullPath, bitmap);
    }

    /** Save the Bitmap as a PNG file path
     * filePath is a name of image and bitmap is Bitmap
     */
    public boolean saveBitmap(String filePath, Bitmap bitmap){

        if (filePath == null || bitmap == null){
            return false;
        }

        File imgFile = new File(filePath);
        boolean createdFilePath = false;
        boolean bitmapCompressed = false;
        boolean streamClosed = false;

        if (imgFile.exists()){
            if (!imgFile.delete()){
                return false;
            }
        }

        try {
            createdFilePath = imgFile.createNewFile();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        FileOutputStream outputStream = null;

        try {
            outputStream = new FileOutputStream(imgFile);
            bitmapCompressed = bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStream);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            bitmapCompressed = false;
        }
        finally {
            if (outputStream != null){
                try {
                    outputStream.flush();
                    outputStream.close();
                    streamClosed = true;
                } catch (IOException e) {
                    e.printStackTrace();
                    streamClosed = false;
                }
            }
        }

        return (createdFilePath && bitmapCompressed && streamClosed);
    }

    /** Create the image path name of imgName in default app directory
     * if create fail then it return empty string
     */
    public String setUpFullImagePath(String imgName){

        File folder = new File(Environment.getExternalStorageDirectory(), DEFAULT_APP_IMAGEDATA_DIRECTORY);

        if (isExternalStorageReadable() && isExternalStorageWritable() && !folder.exists()){
            if (!folder.mkdir()){
                Log.e("Error", "Failed to setup Folder");
                return "";
            }

        }

        return folder.getPath() + "/" + imgName;
    }

    /** Get Int value from SharedPreferences at "Key"
     * it will return key value if key not found it will return 0;
     */
    public Integer getInt(String key){
        return sharedPreferences.getInt(key, 0);
    }

    /** ArrayList of Integer from SharedPreference Key
     * it will return Integer ArrayList
     */
    public ArrayList<Integer> getInList(String key){

        String[] myList = TextUtils.split(sharedPreferences.getString(key, " "), ",=,");
        ArrayList<String> stringArrayList = new ArrayList<>(Arrays.asList(myList));
        ArrayList<Integer> newList = new ArrayList<Integer>();

        for (String item : stringArrayList){
            newList.add(Integer.parseInt(item));
        }

        return newList;
    }

    /** Get Double value From SharedPreference at "key"
     * it will return key if not found return 0
     */
    public double putDouble(String key){
        String number = sharedPreferences.getString(key, "");

        try {
            return Double.parseDouble(number);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    /** ArrayList of double from SharedPreference
     * it return double Arraylist
     */
    public ArrayList<Double> getDoubleList(String key){
        String[] myList = TextUtils.split(sharedPreferences.getString(key, ""), ",=,");
        ArrayList<String> arrayList = new ArrayList<>(Arrays.asList(myList));
        ArrayList<Double> newArrayList = new ArrayList<Double>();

        for (String item : arrayList){
            newArrayList.add(Double.parseDouble(item));
        }

        return newArrayList;
    }

    /** Get Float value From SharedPreference at "key"
     * it will return key if not found return 0
     */
    public Float putFloat(String key){
        return sharedPreferences.getFloat(key, 0);
    }

    /** ArrayList of Float from SharedPreference
     * it return Arraylist of Float
     */
    public ArrayList<Float> getFloatList(String key){
        String[] myList = TextUtils.split(sharedPreferences.getString(key, ""), ",=,");
        ArrayList<String> arrayList = new ArrayList<>(Arrays.asList(myList));
        ArrayList<Float> newArrayList = new ArrayList<Float>();

        for (String item : arrayList){
            newArrayList.add(Float.parseFloat(item));
        }

        return newArrayList;
    }

    /** ArrayList of Long from SharedPreference at "Key"
     * it return key value if not found return 0
     */
    public Long getLong(String key){
        return sharedPreferences.getLong(key, 0);
    }

    /** ArrayList of Long from SharedPreference
     * it return Arraylist of Long
     */
    public ArrayList<Long> getLongList(String key){
        String[] myList = TextUtils.split(sharedPreferences.getString(key, ""), ",=,");
        ArrayList<String> arrayList = new ArrayList<>(Arrays.asList(myList));
        ArrayList<Long> newArrayList = new ArrayList<Long>();

        for (String item : arrayList){
            newArrayList.add(Long.parseLong(item));
        }

        return newArrayList;
    }


    /** ArrayList of String from SharedPreference at "Key"
     * it return key value if not found return "" empty string
     */
    public String getStrings(String key){
        return sharedPreferences.getString(key, "");
    }

    /** ArrayList of String from SharedPreference
     * it return Arraylist of String
     */
    public ArrayList<String> getStringList(String key){
        ArrayList<String> arrayList = new ArrayList<>(Arrays.asList(
                TextUtils.split(sharedPreferences.getString(key, ""), "=")));

        return arrayList;
    }

    /** ArrayList of String from SharedPreference at "Key"
     * it return key value if not found return "" empty string
     */
    public Boolean getBooleans(String key){
        return sharedPreferences.getBoolean(key, false);
    }

    /** ArrayList of String from SharedPreference
     * it return Arraylist of String
     */
    public ArrayList<Boolean> getBooleanList(String key){
        ArrayList<String> myList = getStringList(key);
        ArrayList<Boolean> newArrayList = new ArrayList<Boolean>();

        for (String item : myList){
            if (item.equals("true")){
                newArrayList.add(true);
            }
            else {
                newArrayList.add(false);
            }
        }

        return newArrayList;
    }

    //Method
    public ArrayList<PopularItemModel> getItemsObjects(String key){

        Gson gson = new Gson();

        ArrayList<String> objectsList = getStringList(key);
        ArrayList<PopularItemModel> itemLists = new ArrayList<PopularItemModel>();

        for (String objects : objectsList){
            PopularItemModel popularItem = gson.fromJson(objects, PopularItemModel.class);

            itemLists.add(popularItem);
        }

        return itemLists;
    }

    /** Generic Method*/
    public <T> T getObjectofT(String key, Class<T> clsOfT){

        Gson gson = new Gson();

        String objects = getStrings(key);
        Object value = gson.fromJson(objects, clsOfT);

        if (value == null){
            throw new NullPointerException();
        }

        return (T) value;
    }


    /** Put Int Value into SharedPreference with "key"
     * and Value is Int
     */
    public void putIntValue(String key, int value){
        checkForNullKey(key);
        sharedPreferences.edit().putInt(key, value).apply();
    }

    /** Put ArrayList of Integer into sharedPreference with "Key"
     * it add integer into arraylist
     */
    public void getIntegerList(String key, ArrayList<Integer> intList){

        checkForNullKey(key);
        Integer[] integerList = intList.toArray(new Integer[intList.size()]);
        sharedPreferences.edit().putString(key, TextUtils.join(",=,", integerList)).apply();
    }

    /** Put Float value into SharedPreference with "Key"
     * its value is Float
     */
    public void putDouble(String key, double value){
        checkForNullKey(key);
        putString(key, String.valueOf(value));
    }

    /** Put ArrayList of Double into SharedPreference with "Key"
     * it add Double into ArrayList
     */
    public void putDoubleList(String key, ArrayList<Double> doubleList){
        checkForNullKey(key);
        Double[] doubleLists = doubleList.toArray(new Double[doubleList.size()]);
        sharedPreferences.edit().putString(key, TextUtils.join(",=,", doubleLists)).apply();
    }

    /** Put Float value into SharedPreference with "Key"
     * its value Float
     */
    public void putFloat(String key, Float value){
        checkForNullKey(key);
        sharedPreferences.edit().putFloat(key, value).apply();
    }


    /** Put String value into SharedPreference with "Key"
     * its value String
     */
    public void putString(String key, String value){
        checkForNullKey(key);
        checkForNullValue(value);
        sharedPreferences.edit().putString(key, value).apply();
    }

    /** Put ArrayList of String into sharedPreference with "Key"
     * it add String into arraylist
     */
    public void putStringList(String key, ArrayList<String> stringList){
        checkForNullKey(key);
        String[] stringLists = stringList.toArray(new String[stringList.size()]);
        sharedPreferences.edit().putString(key, TextUtils.join(",=,", stringLists)).apply();
    }

    /** Put Long value into SharedPreference with "Key"
     * its value Long
     */
    public void putLong(String key, Long value){
        checkForNullKey(key);
        sharedPreferences.edit().putLong(key, value).apply();
    }

    /** Put Arraylist of Long into SharedPreference with "Key"
     * it add Long into ArrayList
     */
    public void putLonglist(String key, ArrayList<Long> longList){
        checkForNullKey(key);
        Long[] longLists = longList.toArray(new Long[longList.size()]);
        sharedPreferences.edit().putString(key, TextUtils.join(",=,", longLists)).apply();
    }

    /** Put Boolean value into SharedPreference with "Key"
     * its value Boolean
     */
    public void putBoolean(String key, Boolean value){
        checkForNullKey(key);
        sharedPreferences.edit().putBoolean(key, value).apply();
    }

    /** Put Arraylist of Boolean into SharedPreference with "Key"
     * it add Boolean into ArrayList
     */
    public void putBooleanList(String key, ArrayList<Boolean> booleansList){
        checkForNullKey(key);
        ArrayList<String> newBooleanList = new ArrayList<String>();

        for (Boolean item : booleansList){
            if (item){
                newBooleanList.add("true");
            }
            else {
                newBooleanList.add("false");
            }
        }

        putStringList(key, newBooleanList);
    }









    /** Null key would corrupt it make sharedPreference file unreadable this if for prevent it*/
    public void checkForNullKey(String key){
        if (key == null){
            throw new NullPointerException();
        }
    }

    /** Value would corrupt it make sharedPreference file unreadable this if for prevent it*/
    public void checkForNullValue(String value){
        if (value == null){
            throw new NullPointerException();}
    }

}
