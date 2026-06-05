package com.example.assignment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.card.MaterialCardView;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Locale;

public class HomeFragment extends Fragment {

    private Spinner spinnerPetrolType;
    private TextInputEditText etPetrolPrice, etFuelUsage;
    private MaterialSwitch switchEligibility;
    private MaterialCardView cardResult;
    private TextView tvTotalCost, tvBudiRebate, tvTotalSaving;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // Initialize views
        spinnerPetrolType = view.findViewById(R.id.spinner_petrol_type);
        etPetrolPrice = view.findViewById(R.id.et_petrol_price);
        etFuelUsage = view.findViewById(R.id.et_fuel_usage);
        switchEligibility = view.findViewById(R.id.switch_eligibility);
        cardResult = view.findViewById(R.id.card_result);
        tvTotalCost = view.findViewById(R.id.tv_total_cost);
        tvBudiRebate = view.findViewById(R.id.tv_budi_rebate);
        tvTotalSaving = view.findViewById(R.id.tv_total_saving);
        Button btnCalculate = view.findViewById(R.id.btn_calculate);

        btnCalculate.setOnClickListener(v -> calculatePetrolCost());

        return view;
    }

    private void calculatePetrolCost() {
        String priceStr = etPetrolPrice.getText().toString();
        String usageStr = etFuelUsage.getText().toString();

        // Input Validation
        if (TextUtils.isEmpty(priceStr)) {
            etPetrolPrice.setError(getString(R.string.error_empty_price));
            return;
        }
        if (TextUtils.isEmpty(usageStr)) {
            etFuelUsage.setError(getString(R.string.error_empty_usage));
            return;
        }

        double price = Double.parseDouble(priceStr);
        double usage = Double.parseDouble(usageStr);
        String petrolType = spinnerPetrolType.getSelectedItem().toString();
        boolean isEligible = switchEligibility.isChecked();

        // Calculations
        double totalCost = price * usage;
        double rebate = 0.0;

        // Rebate Logic: RON95 AND Eligible
        if (petrolType.equals("RON95") && isEligible) {
            rebate = usage * 1.99;
        }

        double totalSaving = totalCost - rebate;

        // Display results
        tvTotalCost.setText(String.format(Locale.getDefault(), getString(R.string.total_cost), totalCost));
        tvBudiRebate.setText(String.format(Locale.getDefault(), getString(R.string.budi_rebate), rebate));
        tvTotalSaving.setText(String.format(Locale.getDefault(), getString(R.string.total_saving), totalSaving));

        cardResult.setVisibility(View.VISIBLE);
        Toast.makeText(getContext(), "Calculation Successful", Toast.LENGTH_SHORT).show();
    }
}
