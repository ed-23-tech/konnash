package com.konnash.merchant.utils;
import android.content.Context;
import android.content.SharedPreferences;
public class SharedPrefManager {
    
    private static SharedPreferences prefs;
    private static SharedPrefManager instance;
    
    private SharedPrefManager(Context context) {
        prefs = context.getSharedPreferences(Constants.PREFS_NAME, Context.MODE_
    }
    
    public static synchronized SharedPrefManager getInstance(Context context) {
        if (instance == null) {
            instance = new SharedPrefManager(context);
        }
        return instance;
    }
    
    // User Data
    public void saveUserPhone(String phone) {
        prefs.edit().putString(Constants.KEY_USER_PHONE, phone).apply();
    }
    
    public String getUserPhone() {
        return prefs.getString(Constants.KEY_USER_PHONE, "");
    }
    
    public void saveShopName(String shopName) {
        prefs.edit().putString(Constants.KEY_SHOP_NAME, shopName).apply();
    }
    
    public String getShopName() {
        return prefs.getString(Constants.KEY_SHOP_NAME, "gg");
    }
    
    public void setLoggedIn(boolean isLoggedIn) {
        prefs.edit().putBoolean(Constants.KEY_IS_LOGGED_IN, isLoggedIn).apply()
    }
    
    public boolean isLoggedIn() {
        return prefs.getBoolean(Constants.KEY_IS_LOGGED_IN, false);
    }
    
    // Settings
    public void setLanguage(String language) {
        prefs.edit().putString(Constants.KEY_LANGUAGE, language).apply();
    }
    
    public String getLanguage() {
        return prefs.getString(Constants.KEY_LANGUAGE, Constants.LANGUAGE_ENGLIS
    }
    
    public void setHourFormat(String format) {
        prefs.edit().putString(Constants.KEY_HOUR_FORMAT, format).apply();
    }
    
    public String getHourFormat() {
        return prefs.getString(Constants.KEY_HOUR_FORMAT, Constants.FORMAT_24H)
    }
    
    public void setAppLockEnabled(boolean enabled) {
        prefs.edit().putBoolean(Constants.KEY_APP_LOCK_ENABLED, enabled).apply(
    }
    
    public boolean isAppLockEnabled() {
        return prefs.getBoolean(Constants.KEY_APP_LOCK_ENABLED, false);
    }
    
    // Clear all data
    public void clearAll() {
        prefs.edit().clear().apply();
    }
}