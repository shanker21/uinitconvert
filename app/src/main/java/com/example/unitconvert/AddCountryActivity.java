package com.example.unitconvert;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.Nullable;

public class AddCountryActivity extends Activity implements View.OnClickListener {

    private Button addTodobutton;
    private EditText subjectEditText;
    private EditText descEditeText;
    private DBManager dbManager;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Add Record");
        setContentView(R.layout.activity_add_country);
        subjectEditText = findViewById(R.id.subject_edittext);
        descEditeText = findViewById(R.id.description_edittext);
        addTodobutton = findViewById(R.id.add_record);


        dbManager = new DBManager(this);
        dbManager.open();
        addTodobutton.setOnClickListener(this);
    }

    public void onClick(View view) {

        if (view.getId() == R.id.add_record) {

            String name = subjectEditText.getText().toString().trim();
            String desc = descEditeText.getText().toString().trim();

            dbManager.insert(name, desc);

            Intent main = new Intent(AddCountryActivity.this, CountryList.class);
            main.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);

            startActivity(main);
            finish();
        }
    }

}
