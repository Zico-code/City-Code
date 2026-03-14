package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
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

        List<Zipcode> list = zipcodes.getList();
        ArrayAdapter<Zipcode> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, list);
        listView.setAdapter(adapter);

        editCode = findViewById(R.id.editTextNumber1);
        editCity = findViewById(R.id.editTextNumber2);
    }

    public void onClick(View view) {
        if (view.getId() == R.id.button1) //Clear
        {
            editCode.setText("");
            editCity.setText("");
            List<Zipcode> list = zipcodes.getList();
            ArrayAdapter<Zipcode> adapter = new ArrayAdapter<>(this,
                    android.R.layout.simple_list_item_1, list);
            listView.setAdapter(adapter);
        } else {                           //Search
            String code = editCode.getText().toString();
            String city = editCity.getText().toString();

            if (code.isEmpty() && city.isEmpty()) {
                Toast.makeText(this, "Specify something  >_<",
                        Toast.LENGTH_LONG).show();
                return;
            }
            List<Zipcode> list = zipcodes.search(code, city);

            ArrayAdapter<Zipcode> adapter = new ArrayAdapter<>(this,
                    android.R.layout.simple_list_item_1, list);
            listView.setAdapter(adapter);
        }
    }
}
