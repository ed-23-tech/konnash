package com.konnash.merchant;
import android.os.Bundle;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.konnash.merchant.ui.fragments.CreditbookFragment;
import com.konnash.merchant.ui.fragments.CashbookFragment;
import com.konnash.merchant.ui.fragments.MoreFragment;
import com.konnash.merchant.utils.SharedPrefManager;
public class MainActivity extends AppCompatActivity {
    private Button creditbookTab;
    private Button cashbookTab;
    private Button moreTab;
    private FrameLayout fragmentContainer;
    private FragmentManager fragmentManager;
    private SharedPrefManager prefManager;
    private String currentTab = "creditbook";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        prefManager = SharedPrefManager.getInstance(this);
        fragmentManager = getSupportFragmentManager();
        initViews();
        setupTabButtons();
        showFragment("creditbook");
    }
    private void initViews() {
        creditbookTab = findViewById(R.id.creditbook_tab);
        cashbookTab = findViewById(R.id.cashbook_tab);
        moreTab = findViewById(R.id.more_tab);
        fragmentContainer = findViewById(R.id.fragment_container);
    }
    private void setupTabButtons() {
        creditbookTab.setOnClickListener(v -> showFragment("creditbook"));
        cashbookTab.setOnClickListener(v -> showFragment("cashbook"));
        moreTab.setOnClickListener(v -> showFragment("more"));
    }
    private void showFragment(String tabId) {
        currentTab = tabId;
        Fragment fragment = null;
        switch (tabId) {
            case "creditbook":
                fragment = new CreditbookFragment();
                break;
            case "cashbook":
                fragment = new CashbookFragment();
                break;
            case "more":
                fragment = new MoreFragment();
                break;
        }
        if (fragment != null) {
            fragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .commit();
        }
        updateTabButtons();
    }
    private void updateTabButtons() {
        creditbookTab.setTextColor(currentTab.equals("creditbook") ? 0xFF2196F3 
        cashbookTab.setTextColor(currentTab.equals("cashbook") ? 0xFF2196F3 : 0x
        moreTab.setTextColor(currentTab.equals("more") ? 0xFF2196F3 : 0xFF9E9E9E
    }
    public String getShopName() {
        return prefManager.getShopName();
    }
    public void logout() {
        prefManager.clearAll();
        finish();
    }
}