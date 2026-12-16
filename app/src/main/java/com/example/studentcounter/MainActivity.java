package com.example.studentcounter;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    EditText etName, etSection;
    Button btnSave, btnView;
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etSection = findViewById(R.id.etSection);
        btnSave = findViewById(R.id.btnSave);
        btnView = findViewById(R.id.btnView);

        db = FirebaseFirestore.getInstance();

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveStudent();
            }
        });

        btnView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, ViewStudentsActivity.class));
            }
        });
    }

    private void saveStudent() {
        final String name = etName.getText().toString().trim();
        final String section = etSection.getText().toString().trim();

        // Step 1: validation - agar koi field khali hai to save nahi karna
        if (name.isEmpty() || section.isEmpty()) {
            Toast.makeText(this, "Please enter both name and section", Toast.LENGTH_SHORT).show();
            return;
        }

        btnSave.setEnabled(false); // dobara click se bachne ke liye

        // Counter document: counters/studentCounter  (field: next)
        final DocumentReference counterRef = db.collection("counters").document("studentCounter");

        // Step 2: transaction - counter parho, student likho, counter +1 karo.
        // Agar koi step fail ho jaye to kuch bhi save nahi hota,
        // is liye counter sirf successful write ke baad barhta hai.
        db.runTransaction(transaction -> {
            DocumentSnapshot counterSnap = transaction.get(counterRef);

            long next = 1; // pehli dafa counter document nahi hota
            if (counterSnap.exists() && counterSnap.getLong("next") != null) {
                next = counterSnap.getLong("next");
            }

            String docId = String.format(Locale.US, "Student-%02d", next);

            Map<String, Object> student = new HashMap<>();
            student.put("name", name);
            student.put("section", section);
            transaction.set(db.collection("students").document(docId), student);

            Map<String, Object> counterData = new HashMap<>();
            counterData.put("next", next + 1);
            transaction.set(counterRef, counterData);

            return docId;
        }).addOnSuccessListener(docId -> {
            Toast.makeText(MainActivity.this, "Saved as " + docId, Toast.LENGTH_LONG).show();
            etName.setText("");
            etSection.setText("");
            btnSave.setEnabled(true);
        }).addOnFailureListener(e -> {
            Toast.makeText(MainActivity.this, "Save failed: " + e.getMessage(), Toast.LENGTH_LONG).show();
            btnSave.setEnabled(true);
        });
    }
}
