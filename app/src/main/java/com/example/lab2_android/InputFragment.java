package com.example.lab2_android;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class InputFragment extends Fragment {

    private Spinner spinner;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_input, container, false);

        spinner = view.findViewById(R.id.spinner_languages);
        Button btnOk = view.findViewById(R.id.btn_ok);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                requireContext(),
                R.array.programming_languages,
                android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
        spinner.setSelection(0);

        btnOk.setOnClickListener(v -> {
            if (spinner.getSelectedItemPosition() == 0) {
                Toast.makeText(requireContext(), "Завершіть введення даних!", Toast.LENGTH_SHORT).show();
                return;
            }

            String selectedLanguage = spinner.getSelectedItem().toString();

            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).showResult(selectedLanguage);
            }
        });

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        if (spinner != null) {
            spinner.setSelection(0);
        }
    }
}