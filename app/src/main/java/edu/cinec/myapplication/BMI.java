package edu.cinec.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class BMI extends AppCompatActivity {

    EditText editHeight, editWeight;
    Button btnCalculate, btnBack, btnExit;
    TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_bmi);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize views
        editHeight = findViewById(R.id.editTextText3); // Height input
        editWeight = findViewById(R.id.editTextText4); // Weight input
        btnCalculate = findViewById(R.id.button13);    // BMI button
        btnBack = findViewById(R.id.button14);         // Back button
        btnExit = findViewById(R.id.button15);         // Exit button
        textResult = findViewById(R.id.textViewBMIResult); // Result TextView

        // Calculate BMI
        btnCalculate.setOnClickListener(v -> {
            String heightStr = editHeight.getText().toString().trim();
            String weightStr = editWeight.getText().toString().trim();

            if (!heightStr.isEmpty() && !weightStr.isEmpty()) {
                try {
                    double height = Double.parseDouble(heightStr) / 100; // Convert cm to meters
                    double weight = Double.parseDouble(weightStr);
                    double bmi = weight / (height * height);
                    String bmiText = String.format("Your BMI: %.2f", bmi);
                    textResult.setText(bmiText);
                } catch (NumberFormatException e) {
                    textResult.setText("Invalid input");
                }
            } else {
                textResult.setText("Enter both height and weight");
            }
        });

        // Back button
        btnBack.setOnClickListener(v -> finish()); // Goes back to Category page

        // Exit button
        btnExit.setOnClickListener(v -> finishAffinity()); // Closes the app
    }
}
