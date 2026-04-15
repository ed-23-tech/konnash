package com.konnash.merchant.ui.dialogs;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.Toast;
import androidx.fragment.app.DialogFragment;
import com.konnash.merchant.R;
import com.konnash.merchant.utils.Constants;
import com.konnash.merchant.utils.SharedPrefManager;
public class SettingsDialog extends DialogFragment {
    private RadioGroup languageGroup;
    private RadioGroup hourFormatGroup;
    private Switch appLockSwitch;
    private Button saveButton;
    private SharedPrefManager prefManager;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bund
        return inflater.inflate(R.layout.dialog_settings, container, false);
    }
    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        prefManager = SharedPrefManager.getInstance(getContext());
        languageGroup = view.findViewById(R.id.language_group);
        hourFormatGroup = view.findViewById(R.id.hour_format_group);
        appLockSwitch = view.findViewById(R.id.app_lock_switch);
        saveButton = view.findViewById(R.id.save_button);
        String currentLanguage = prefManager.getLanguage();
        if (currentLanguage.equals(Constants.LANGUAGE_ENGLISH)) {
            languageGroup.check(R.id.english_radio);
        } else if (currentLanguage.equals(Constants.LANGUAGE_FRENCH)) {
            languageGroup.check(R.id.french_radio);
        }
        String currentFormat = prefManager.getHourFormat();
        if (currentFormat.equals(Constants.FORMAT_24H)) {
            hourFormatGroup.check(R.id.format_24h_radio);
        } else {
            hourFormatGroup.check(R.id.format_12h_radio);
        }
        appLockSwitch.setChecked(prefManager.isAppLockEnabled());
        saveButton.setOnClickListener(v -> saveSettings());
    }
    private void saveSettings() {
        int selectedLanguageId = languageGroup.getCheckedRadioButtonId();
        RadioButton selectedLanguage = getView().findViewById(selectedLanguageId
        if (selectedLanguage != null) {
            String language = selectedLanguage.getText().toString();
            prefManager.setLanguage(language);
        }
        int selectedFormatId = hourFormatGroup.getCheckedRadioButtonId();
        RadioButton selectedFormat = getView().findViewById(selectedFormatId);
        if (selectedFormat != null) {
            String format = selectedFormat.getText().toString().contains("24") ?
            prefManager.setHourFormat(format);
        }
        prefManager.setAppLockEnabled(appLockSwitch.isChecked());
        Toast.makeText(getContext(), "Settings saved", Toast.LENGTH_SHORT).show
        dismiss();
    }
}
