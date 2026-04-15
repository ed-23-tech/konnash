package com.konnash.merchant.activities;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.appcompat.app.AppCompatActivity;
import com.konnash.merchant.R;
import com.konnash.merchant.MainActivity;
import com.konnash.merchant.utils.Constants;
import com.konnash.merchant.utils.SharedPrefManager;
public class OnboardingActivity extends AppCompatActivity {
    private ViewFlipper viewFlipper;
    private LinearLayout dotsContainer;
    private Button startButton;
    private Button prevButton;
    private Button nextButton;
    private String[] titles = {
        "Welcome to Konnash",
        "Access all your credits and payments reports easily from any device",
        "Create an account for each one of your customers",
        "Send Free & automatic payments reminders send via WhatsApp",
        "Add notes and images for each of your transactions"
    };
    private String[] subtitles = {
        "Track credits and payments. Simplify and speed up collection",
        "", "", "", ""
    };
    private int[] illustrations = {
        R.drawable.ic_merchant,
        R.drawable.ic_reports,
        R.drawable.ic_customers,
        R.drawable.ic_reminders,
        R.drawable.ic_notes
    };
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);
        SharedPrefManager prefManager = SharedPrefManager.getInstance(this);
        if (prefManager.isLoggedIn()) {
            startActivity(new Intent(this, MainActivity.class));
            finish();
            return;
        }
        initViews();
        setupSlides();
        setupButtons();
    }
    private void initViews() {
        viewFlipper = findViewById(R.id.view_flipper);
        dotsContainer = findViewById(R.id.dots_container);
        startButton = findViewById(R.id.start_button);
        prevButton = findViewById(R.id.prev_button);
        nextButton = findViewById(R.id.next_button);
    }
    private void setupSlides() {
        for (int i = 0; i < titles.length; i++) {
            View slide = createSlide(i);
            viewFlipper.addView(slide);
        }
        for (int i = 0; i < titles.length; i++) {
            View dot = createDot(i);
            dotsContainer.addView(dot);
        }
    }
    private View createSlide(int position) {
        View slide = getLayoutInflater().inflate(R.layout.slide_onboarding, nul
        ImageView illustration = slide.findViewById(R.id.illustration);
        illustration.setImageResource(illustrations[position]);
        TextView title = slide.findViewById(R.id.title);
        title.setText(titles[position]);
        TextView subtitle = slide.findViewById(R.id.subtitle);
        if (!subtitles[position].isEmpty()) {
            subtitle.setText(subtitles[position]);
            subtitle.setVisibility(View.VISIBLE);
        } else {
            subtitle.setVisibility(View.GONE);
        }
        return slide;
    }
    private View createDot(int position) {
        View dot = new View(this);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(10, 10
        params.setMargins(5, 0, 5, 0);
        dot.setLayoutParams(params);
        dot.setBackgroundColor(position == 0 ? Constants.COLOR_PRIMARY : 0xFFBDD
        dot.setTag(position);
        dot.setOnClickListener(v -> {
            viewFlipper.setDisplayedChild(position);
            updateDots();
        });
        return dot;
    }
    private void setupButtons() {
        prevButton.setOnClickListener(v -> {
            if (viewFlipper.getDisplayedChild() > 0) {
                viewFlipper.setDisplayedChild(viewFlipper.getDisplayedChild() - 
                updateDots();
            }
        });
        nextButton.setOnClickListener(v -> {
            if (viewFlipper.getDisplayedChild() < titles.length - 1) {
                viewFlipper.setDisplayedChild(viewFlipper.getDisplayedChild() + 
                updateDots();
            }
        });
        startButton.setOnClickListener(v -> {
            startActivity(new Intent(OnboardingActivity.this, LoginActivity.clas
            finish();
        });
    }
    private void updateDots() {
        int current = viewFlipper.getDisplayedChild();
        for (int i = 0; i < dotsContainer.getChildCount(); i++) {
            View dot = dotsContainer.getChildAt(i);
            dot.setBackgroundColor(i == current ? Constants.COLOR_PRIMARY : 0xF
        }
    }
}