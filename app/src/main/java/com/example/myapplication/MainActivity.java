package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private final Zipcodes zipcodes = new Zipcodes();
    private ListView listView;
    private EditText editCode;
    private EditText editCity;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        listView = findViewById(R.id.listView1);
        editCode = findViewById(R.id.editTextNumber1);
        editCity = findViewById(R.id.editTextNumber2);

        List<Zipcode> list = zipcodes.getList();
        ArrayAdapter<Zipcode> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, list);
        listView.setAdapter(adapter);

        Button btnAdd = findViewById(R.id.button);
        btnAdd.setOnClickListener(v -> {
            String newCode = editCode.getText().toString();
            String newCity = editCity.getText().toString();
            if (newCode.isEmpty() || newCity.isEmpty()) {
                Toast.makeText(MainActivity.this, "Please enter all requirements", Toast.LENGTH_SHORT).show();
            } else {
                list.add(new Zipcode(newCode, newCity));
                adapter.notifyDataSetChanged();
                editCode.setText("");
                editCity.setText("");
            }
        });
    }
}
