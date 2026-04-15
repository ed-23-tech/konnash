package com.konnash.merchant.ui.dialogs;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.fragment.app.DialogFragment;
import com.konnash.merchant.R;
import com.konnash.merchant.models.Customer;
public class AddContactDialog extends DialogFragment {
    private String type;
    private EditText nameInput;
    private EditText phoneInput;
    private EditText addressInput;
    private Button confirmButton;
    private Button cancelButton;
    public AddContactDialog(String type) {
        this.type = type;
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bund
        return inflater.inflate(R.layout.dialog_add_contact, container, false);
    }
    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        nameInput = view.findViewById(R.id.name_input);
        phoneInput = view.findViewById(R.id.phone_input);
        addressInput = view.findViewById(R.id.address_input);
        confirmButton = view.findViewById(R.id.confirm_button);
        cancelButton = view.findViewById(R.id.cancel_button);
        String title = type.equals("customer") ? "ADD CUSTOMER" : "ADD SUPPLIER
        getDialog().setTitle(title);
        confirmButton.setOnClickListener(v -> saveContact());
        cancelButton.setOnClickListener(v -> dismiss());
    }
    private void saveContact() {
        String name = nameInput.getText().toString().trim();
        String phone = phoneInput.getText().toString().trim();
        String address = addressInput.getText().toString().trim();
        if (name.isEmpty() || phone.isEmpty()) {
            Toast.makeText(getContext(), "Please fill all fields", Toast.LENGTH_
            return;
        }
        Customer customer = new Customer(name, phone, address, type);
        Toast.makeText(getContext(), type + " added successfully", Toast.LENGTH_
        dismiss();
    }
}