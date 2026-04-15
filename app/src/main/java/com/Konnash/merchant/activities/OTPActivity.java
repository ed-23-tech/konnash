package com.konnash.merchant.activities;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.konnash.merchant.R;
public class OTPActivity extends AppCompatActivity {
    private EditText[] otpInputs;
    private Button continueButton;
    private TextView timerText;
    private String phoneNumber;
    private CountDownTimer countDownTimer;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_otp);
        phoneNumber = getIntent().getStringExtra("phone");
        initViews();
        setupOTPInputs();
        startTimer();
    }
    private void initViews() {
        TextView title = findViewById(R.id.title);
        title.setText("Please enter the confirmation code received");
        TextView phoneDisplay = findViewById(R.id.phone_display);
        phoneDisplay.setText("A 6-digit code has been sent to +213" + phoneNumbe
        timerText = findViewById(R.id.timer_text);
        continueButton = findViewById(R.id.continue_button);
        continueButton.setEnabled(false);
        continueButton.setOnClickListener(v -> {
            String otp = getOTP();
            if (otp.length() == 6) {
                Intent intent = new Intent(OTPActivity.this, ShopSetupActivity.c
                startActivity(intent);
                finish();
            }
        });
    }
    private void setupOTPInputs() {
        LinearLayout otpContainer = findViewById(R.id.otp_container);
        otpInputs = new EditText[6];
        for (int i = 0; i < 6; i++) {
            EditText otpField = new EditText(this);
            otpField.setInputType(android.text.InputType.TYPE_CLASS_NUMBER);
            otpField.setMaxLines(1);
            otpField.setTextSize(20);
            otpField.setTextColor(0xFF1565C0);
            otpField.setGravity(android.view.Gravity.CENTER);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(42
            params.setMargins(5, 0, 5, 0);
            otpField.setLayoutParams(params);
            final int index = i;
            otpField.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int co
                @Override
                public void onTextChanged(CharSequence s, int start, int before
                    if (s.length() == 1 && index < 5) {
                        otpInputs[index + 1].requestFocus();
                    } else if (s.length() == 0 && index > 0) {
                        otpInputs[index - 1].requestFocus();
                    }
                    updateContinueButton();
                }
                @Override
                public void afterTextChanged(Editable s) {}
            });
            otpInputs[i] = otpField;
            otpContainer.addView(otpField);
        }
    }
    private void startTimer() {
        countDownTimer = new CountDownTimer(54000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                long seconds = millisUntilFinished / 1000;
                timerText.setText("You can resend the code in " + seconds + " se
            }
            @Override
            public void onFinish() {
                timerText.setText("Code expired. Please request a new one.");
            }
        };
        countDownTimer.start();
    }
    private String getOTP() {
        StringBuilder otp = new StringBuilder();
        for (EditText input : otpInputs) {
            otp.append(input.getText().toString());
        }
        return otp.toString();
    }
    private void updateContinueButton() {
        String otp = getOTP();
        continueButton.setEnabled(otp.length() == 6);
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }
}