package com.example.communityhealthy;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText etName, etAge;
    private CheckBox cbFever, cbCough, cbHeadache, cbStomachPain;
    private RadioGroup rgSeverity;
    private Button btnSubmit;
    private TextView tvSummary;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        etName = findViewById(R.id.etName);
        etAge = findViewById(R.id.etAge);
        cbFever = findViewById(R.id.cbFever);
        cbCough = findViewById(R.id.cbCough);
        cbHeadache = findViewById(R.id.cbHeadache);
        cbStomachPain = findViewById(R.id.cbStomachPain);
        rgSeverity = findViewById(R.id.rgSeverity);
        btnSubmit = findViewById(R.id.btnSubmit);
        tvSummary = findViewById(R.id.tvSummary);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                displaySummary();
            }
        });
    }

    private void displaySummary() {
        String name = etName.getText().toString().trim();
        String age = etAge.getText().toString().trim();

        if (name.isEmpty() || age.isEmpty()) {
            Toast.makeText(this, "Please enter name and age", Toast.LENGTH_SHORT).show();
            return;
        }

        // Collect Symptoms
        List<String> symptoms = new ArrayList<>();
        if (cbFever.isChecked()) symptoms.add("Fever");
        if (cbCough.isChecked()) symptoms.add("Cough");
        if (cbHeadache.isChecked()) symptoms.add("Headache");
        if (cbStomachPain.isChecked()) symptoms.add("Stomach Pain");

        if (symptoms.isEmpty()) {
            Toast.makeText(this, "Please select at least one symptom", Toast.LENGTH_SHORT).show();
            return;
        }

        // Collect Severity
        int selectedSeverityId = rgSeverity.getCheckedRadioButtonId();
        if (selectedSeverityId == -1) {
            Toast.makeText(this, "Please select severity level", Toast.LENGTH_SHORT).show();
            return;
        }
        RadioButton selectedSeverity = findViewById(selectedSeverityId);
        String severity = selectedSeverity.getText().toString();

        // Build summary
        StringBuilder summary = new StringBuilder();
        summary.append("Patient Details:\n");
        summary.append("Name: ").append(name).append("\n");
        summary.append("Age: ").append(age).append("\n\n");
        summary.append("Symptoms: ").append(String.join(", ", symptoms)).append("\n");
        summary.append("Severity: ").append(severity);

        tvSummary.setText(summary.toString());
    }
}