package com.example.unitconvert;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.Nullable;

public class ModifyCountryActivity extends Activity implements View.OnClickListener {

    private Button updateBtn, deleteBtn;
    private EditText titleText, descText;

    private DBManager dbManager;

    private long id;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setTitle("Modify Record");

        setContentView(R.layout.activity_modify_country);

        dbManager = new DBManager(this);
        dbManager.open();

        titleText = findViewById(R.id.subject_edittext);
        descText = findViewById(R.id.description_edittext);

        updateBtn = findViewById(R.id.btn_update);
        deleteBtn = findViewById(R.id.btn_delete);

        // Get data from previous activity
        Intent intent = getIntent();

        String _id = intent.getStringExtra("id");
        String name = intent.getStringExtra("title");
        String desc = intent.getStringExtra("desc");

        if (_id != null) {
            id = Long.parseLong(_id);
        }

        titleText.setText(name);
        descText.setText(desc);

        updateBtn.setOnClickListener(this);
        deleteBtn.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {

        if (view.getId() == R.id.btn_update) {

            String title = titleText.getText().toString().trim();
            String desc = descText.getText().toString().trim();

            dbManager.update(id, title, desc);

            returnHome();

        } else if (view.getId() == R.id.btn_delete) {

            dbManager.delete(id);

            returnHome();
        }
    }
    public void returnHome() {

        Intent homeIntent = new Intent(
                getApplicationContext(),
                CountryList.class
        );

        homeIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);

        startActivity(homeIntent);

        finish();
    }
}