package com.konnash.merchant.activities;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.konnash.merchant.R;
import com.konnash.merchant.utils.SharedPrefManager;
public class LoginActivity extends AppCompatActivity {
    private EditText phoneInput;
    private Button continueButton;
    private SharedPrefManager prefManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        prefManager = SharedPrefManager.getInstance(this);
        initViews();
        setupListeners();
    }
    private void initViews() {
        TextView title = findViewById(R.id.title);
        title.setText("Please enter your phone number");
        phoneInput = findViewById(R.id.phone_input);
        continueButton = findViewById(R.id.continue_button);
        continueButton.setEnabled(false);
        TextView description = findViewById(R.id.description);
        description.setText("The phone number allows you to access your account 
    }
    private void setupListeners() {
        phoneInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, 
            @Override
            public void onTextChanged(CharSequence s, int start, int before, in
                continueButton.setEnabled(s.length() >= 9);
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });
        continueButton.setOnClickListener(v -> {
            String phone = phoneInput.getText().toString().trim();
            if (phone.length() >= 9) {
                prefManager.saveUserPhone(phone);
                Intent intent = new Intent(LoginActivity.this, OTPActivity.class
                intent.putExtra("phone", phone);
                startActivity(intent);
            } else {
                Toast.makeText(this, "Please enter a valid phone number", Toast
            }
        });
    }
}