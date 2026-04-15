package com.konnash.merchant.ui.fragments;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.konnash.merchant.R;
import com.konnash.merchant.activities.OnboardingActivity;
import com.konnash.merchant.ui.dialogs.SettingsDialog;
import com.konnash.merchant.utils.SharedPrefManager;
public class MoreFragment extends Fragment {
    private LinearLayout settingsContainer;
    private LinearLayout businessCardContainer;
    private LinearLayout inventoryContainer;
    private LinearLayout backupContainer;
    private LinearLayout contactContainer;
    private LinearLayout logoutContainer;
    private SharedPrefManager prefManager;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bund
        return inflater.inflate(R.layout.fragment_more, container, false);
    }
    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        prefManager = SharedPrefManager.getInstance(getContext());
        settingsContainer = view.findViewById(R.id.settings_container);
        businessCardContainer = view.findViewById(R.id.business_card_container)
        inventoryContainer = view.findViewById(R.id.inventory_container);
        backupContainer = view.findViewById(R.id.backup_container);
        contactContainer = view.findViewById(R.id.contact_container);
        logoutContainer = view.findViewById(R.id.logout_container);
        setupClickListeners();
    }
    private void setupClickListeners() {
        settingsContainer.setOnClickListener(v -> showSettingsDialog());
        businessCardContainer.setOnClickListener(v -> showBusinessCard());
        inventoryContainer.setOnClickListener(v -> showInventory());
        backupContainer.setOnClickListener(v -> showBackup());
        contactContainer.setOnClickListener(v -> showContact());
        logoutContainer.setOnClickListener(v -> logout());
    }
    private void showSettingsDialog() {
        SettingsDialog dialog = new SettingsDialog();
        dialog.show(getParentFragmentManager(), "SettingsDialog");
    }
    private void showBusinessCard() {
        // TODO: Show business card screen
    }
    private void showInventory() {
        // TODO: Show inventory screen
    }
    private void showBackup() {
        // TODO: Show backup screen
    }
    private void showContact() {
        // TODO: Show contact screen
    }
    private void logout() {
        prefManager.clearAll();
        Intent intent = new Intent(getContext(), OnboardingActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLE
        startActivity(intent);
    }
}