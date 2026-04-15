package com.konnash.merchant.ui.fragments;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.konnash.merchant.MainActivity;
import com.konnash.merchant.R;
import com.konnash.merchant.ui.dialogs.AddContactDialog;
public class CreditbookFragment extends Fragment {
    private Button addCustomerButton;
    private Button addSupplierButton;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bund
        return inflater.inflate(R.layout.fragment_creditbook, container, false)
    }
    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        MainActivity activity = (MainActivity) getActivity();
        if (activity != null) {
            TextView headerTitle = view.findViewById(R.id.header_title);
            headerTitle.setText(activity.getShopName());
        }
        ImageView illustration = view.findViewById(R.id.illustration);
        illustration.setImageResource(R.drawable.ic_creditbook);
        TextView description = view.findViewById(R.id.description);
        description.setText("Here, you can register all the credits of your cus
        addCustomerButton = view.findViewById(R.id.add_customer_button);
        addSupplierButton = view.findViewById(R.id.add_supplier_button);
        addCustomerButton.setOnClickListener(v -> showAddContactDialog("custome
        addSupplierButton.setOnClickListener(v -> showAddContactDialog("supplie
    }
    private void showAddContactDialog(String type) {
        AddContactDialog dialog = new AddContactDialog(type);
        dialog.show(getParentFragmentManager(), "AddContactDialog");
    }
}