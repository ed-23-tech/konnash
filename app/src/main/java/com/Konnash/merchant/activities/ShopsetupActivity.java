package com.konnash.merchant.activities;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.konnash.merchant.MainActivity;
import com.konnash.merchant.R;
import com.konnash.merchant.utils.SharedPrefManager;
public class ShopSetupActivity extends AppCompatActivity {
    private EditText shopNameInput;
    private Button validateButton;
    private SharedPrefManager prefManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shop_setup);
        prefManager = SharedPrefManager.getInstance(this);
        initViews();
        setupListeners();
    }
    private void initViews() {
        TextView title = findViewById(R.id.title);
        title.setText("Please complete your infos");
        shopNameInput = findViewById(R.id.shop_name_input);
        validateButton = findViewById(R.id.validate_button);
    }
    private void setupListeners() {
        validateButton.setOnClickListener(v -> {
            String shopName = shopNameInput.getText().toString().trim();
            if (shopName.isEmpty()) {
                Toast.makeText(this, "Please enter shop name", Toast.LENGTH_SHOR
                return;
            }
            prefManager.saveShopName(shopName);
            prefManager.setLoggedIn(true);
            Intent intent = new Intent(ShopSetupActivity.this, MainActivity.clas
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY
            startActivity(intent);
            finish();
        });
    }
}