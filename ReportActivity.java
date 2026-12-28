package com.um.projectmad;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class ReportActivity extends AppCompatActivity {

    private Spinner spinnerHazardCategory;
    private EditText etLocation;
    private EditText etDescription;
    private Button btnAttachPhoto;
    private ImageView ivPhotoPreview;
    private Button btnSubmitReport;

    private Uri selectedImageUri = null;

    // Modern gallery picker (no manual storage permission popup needed on modern Android)
    private final ActivityResultLauncher<String> pickImageLauncher =
            registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    selectedImageUri = uri;
                    ivPhotoPreview.setImageURI(uri);
                    ivPhotoPreview.setVisibility(View.VISIBLE);
                    btnAttachPhoto.setText("Change Photo");
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report);

        // Bind views
        spinnerHazardCategory = findViewById(R.id.spinnerHazardCategory);
        etLocation = findViewById(R.id.etLocation);
        etDescription = findViewById(R.id.etDescription);
        btnAttachPhoto = findViewById(R.id.btnAttachPhoto);
        ivPhotoPreview = findViewById(R.id.ivPhotoPreview);
        btnSubmitReport = findViewById(R.id.btnSubmitReport);

        // Populate hazard categories
        String[] categories = {
                "Flooded Pathway",
                "Blocked Drain",
                "Fallen Tree / Branch",
                "Haze / Air Quality",
                "Extreme Heat",
                "Other Weather Hazard"
        };
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                categories
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerHazardCategory.setAdapter(adapter);

        // Photo picker click
        btnAttachPhoto.setOnClickListener(v -> pickImageLauncher.launch("image/*"));

        // Submit button click
        btnSubmitReport.setOnClickListener(v -> handleSubmit());
    }

    private void handleSubmit() {
        String category = spinnerHazardCategory.getSelectedItem().toString();
        String location = etLocation.getText().toString().trim();
        String description = etDescription.getText().toString().trim();

        if (location.isEmpty()) {
            etLocation.setError("Please enter the campus location");
            etLocation.requestFocus();
            return;
        }

        if (description.isEmpty()) {
            etDescription.setError("Please describe the hazard");
            etDescription.requestFocus();
            return;
        }

        String photoUriString = (selectedImageUri != null) ? selectedImageUri.toString() : "";

        // Save report (hook Nuhana's database call right here later)
        saveReport(category, location, description, photoUriString);
    }

    private void saveReport(String category, String location, String description, String photoUri) {
        // Temporary confirmation so you can test the flow now
        Toast.makeText(
                this,
                "Report submitted: " + category + " at " + location,
                Toast.LENGTH_LONG
        ).show();

        // Reset form after submission
        etLocation.setText("");
        etDescription.setText("");
        selectedImageUri = null;
        ivPhotoPreview.setImageDrawable(null);
        ivPhotoPreview.setVisibility(View.GONE);
        btnAttachPhoto.setText("Attach Photo");
    }
}