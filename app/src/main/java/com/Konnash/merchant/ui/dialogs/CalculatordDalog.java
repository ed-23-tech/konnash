package com.konnash.merchant.ui.dialogs;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.DialogFragment;
import com.konnash.merchant.R;
import com.konnash.merchant.models.Transaction;
import com.konnash.merchant.utils.Constants;
public class CalculatorDialog extends DialogFragment {
    private String type;
    private TextView displayText;
    private Button validateButton;
    private GridLayout calculatorGrid;
    private String displayValue = "0,00";
    public CalculatorDialog(String type) {
        this.type = type;
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bund
        return inflater.inflate(R.layout.dialog_calculator, container, false);
    }
    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        displayText = view.findViewById(R.id.display_text);
        validateButton = view.findViewById(R.id.validate_button);
        calculatorGrid = view.findViewById(R.id.calculator_grid);
        String title = type.equals("in") ? "CASH IN" : "CASH OUT";
        getDialog().setTitle(title);
        int accentColor = type.equals("in") ? Constants.COLOR_SUCCESS : Constan
        validateButton.setTextColor(accentColor);
        createCalculatorButtons();
        validateButton.setOnClickListener(v -> saveTransaction());
    }
    private void createCalculatorButtons() {
        String[][] buttons = {
            {"AC", "M+", "M-", "⌫"},
            {"7", "8", "9", "/"},
            {"4", "5", "6", "×"},
            {"1", "2", "3", "-"},
            {"0", ".", "=", "+"}
        };
        for (String[] row : buttons) {
            for (String btn : row) {
                Button button = new Button(getContext());
                button.setText(btn);
                button.setTextSize(16);
                GridLayout.LayoutParams params = new GridLayout.LayoutParams();
                params.width = 0;
                params.height = GridLayout.LayoutParams.WRAP_CONTENT;
                params.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
                button.setLayoutParams(params);
                button.setOnClickListener(v -> handleButtonClick(btn));
                calculatorGrid.addView(button);
            }
        }
    }
    private void handleButtonClick(String value) {
        if (value.equals("AC")) {
            displayValue = "0,00";
        } else if (value.equals("⌫")) {
            if (displayValue.length() > 1) {
                displayValue = displayValue.substring(0, displayValue.length() 
            } else {
                displayValue = "0,00";
            }
        } else if (value.matches("[0-9]")) {
            if (displayValue.equals("0,00")) {
                displayValue = value;
            } else {
                displayValue += value;
            }
        } else if (value.equals(".")) {
            if (!displayValue.contains(",")) {
                displayValue += ",";
            }
        }
        displayText.setText(displayValue + " DZD");
    }
    private void saveTransaction() {
        String amount = displayValue.replace(",", ".");
        try {
            double amountValue = Double.parseDouble(amount);
            Transaction transaction = new Transaction(type, amountValue, "Genera
            Toast.makeText(getContext(), "Transaction saved", Toast.LENGTH_SHORT
            dismiss();
        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), "Invalid amount", Toast.LENGTH_SHORT).s
        }
    }
}