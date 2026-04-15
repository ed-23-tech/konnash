package com.konnash.merchant.ui.fragments;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.konnash.merchant.MainActivity;
import com.konnash.merchant.R;
import com.konnash.merchant.ui.dialogs.CalculatorDialog;
public class CashbookFragment extends Fragment {
    private LinearLayout introContainer;
    private LinearLayout emptyContainer;
    private Button continueButton;
    private Button cashInButton;
    private Button cashOutButton;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bund
        return inflater.inflate(R.layout.fragment_cashbook, container, false);
    }
    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        introContainer = view.findViewById(R.id.intro_container);
        emptyContainer = view.findViewById(R.id.empty_container);
        continueButton = view.findViewById(R.id.continue_button);
        cashInButton = view.findViewById(R.id.cash_in_button);
        cashOutButton = view.findViewById(R.id.cash_out_button);
        introContainer.setVisibility(View.VISIBLE);
        emptyContainer.setVisibility(View.GONE);
        continueButton.setOnClickListener(v -> {
            introContainer.setVisibility(View.GONE);
            emptyContainer.setVisibility(View.VISIBLE);
        });
        MainActivity activity = (MainActivity) getActivity();
        if (activity != null) {
            TextView headerTitle = emptyContainer.findViewById(R.id.header_title
            if (headerTitle != null) {
                headerTitle.setText(activity.getShopName());
            }
        }
        cashInButton.setOnClickListener(v -> showCalculator("in"));
        cashOutButton.setOnClickListener(v -> showCalculator("out"));
    }
    private void showCalculator(String type) {
        CalculatorDialog dialog = new CalculatorDialog(type);
        dialog.show(getParentFragmentManager(), "CalculatorDialog");
    }
}