package edu.cinec.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Category extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_category);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Buttons
        Button btnArms = findViewById(R.id.button2);
        Button btnAbs = findViewById(R.id.button5);
        Button btnLegs = findViewById(R.id.button6);
        Button btnBMI = findViewById(R.id.button7);
        Button btnExit = findViewById(R.id.button8);

        // Navigation
        btnArms.setOnClickListener(v -> startActivity(new Intent(Category.this, Arm.class)));
        btnAbs.setOnClickListener(v -> startActivity(new Intent(Category.this, Abs.class)));
        btnLegs.setOnClickListener(v -> startActivity(new Intent(Category.this, Legs.class)));
        btnBMI.setOnClickListener(v -> startActivity(new Intent(Category.this, BMI.class)));

        // Exit app
        btnExit.setOnClickListener(v -> finishAffinity()); // Closes all activities
    }
}
