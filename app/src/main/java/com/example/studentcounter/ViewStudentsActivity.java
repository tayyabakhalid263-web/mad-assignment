package com.example.studentcounter;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FieldPath;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;

public class ViewStudentsActivity extends AppCompatActivity {

    ListView listView;
    TextView tvMessage;
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_students);

        listView = findViewById(R.id.listStudents);
        tvMessage = findViewById(R.id.tvMessage);
        db = FirebaseFirestore.getInstance();

        loadStudents();
    }

    private void loadStudents() {
        tvMessage.setText("Loading...");

        db.collection("students")
                .orderBy(FieldPath.documentId())
                .get()
                .addOnSuccessListener(result -> {
                    // collection khali ho to message dikhao
                    if (result.isEmpty()) {
                        tvMessage.setText("No students saved yet");
                        return;
                    }

                    ArrayList<String> items = new ArrayList<>();
                    for (QueryDocumentSnapshot doc : result) {
                        String line = doc.getId()
                                + "\nName: " + doc.getString("name")
                                + "\nSection: " + doc.getString("section");
                        items.add(line);
                    }

                    ArrayAdapter<String> adapter = new ArrayAdapter<>(
                            ViewStudentsActivity.this,
                            android.R.layout.simple_list_item_1,
                            items);
                    listView.setAdapter(adapter);
                    tvMessage.setText("");
                })
                .addOnFailureListener(e ->
                        tvMessage.setText("Could not load students: " + e.getMessage()));
    }
}
