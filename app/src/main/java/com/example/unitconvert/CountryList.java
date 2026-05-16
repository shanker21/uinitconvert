package com.example.unitconvert;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class CountryList extends AppCompatActivity {

    private DBManager dbManager;
    private ListView listView;
    private SimpleCursorAdapter adapter;

    final String[] from = new String[]{
            Databasehelper.ID,
            Databasehelper.SUBJECT,
            Databasehelper.DESC
    };

    final int[] to = new int[]{
            R.id.id,
            R.id.title,
            R.id.desc
    };

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.fragment_emp_list);

        dbManager = new DBManager(this);
        dbManager.open();

        Cursor cursor = dbManager.fetch();

        listView = findViewById(R.id.list_view);

        listView.setEmptyView(findViewById(R.id.empty));

        adapter = new SimpleCursorAdapter(
                this,
                R.layout.activity_view_record,
                cursor,
                from,
                to,
                0
        );

        listView.setAdapter(adapter);
        adapter.notifyDataSetChanged();

        // List item click
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {

            @Override
            public void onItemClick(AdapterView<?> parent,
                                    View view,
                                    int position,
                                    long id) {

                TextView idTextView = view.findViewById(R.id.id);
                TextView titleTextView = view.findViewById(R.id.title);
                TextView descTextView = view.findViewById(R.id.desc);

                String countryId = idTextView.getText().toString();
                String title = titleTextView.getText().toString();
                String desc = descTextView.getText().toString();

                Intent modifyIntent = new Intent(
                        getApplicationContext(),
                        ModifyCountryActivity.class
                );

                modifyIntent.putExtra("id", countryId);
                modifyIntent.putExtra("title", title);
                modifyIntent.putExtra("desc", desc);

                startActivity(modifyIntent);
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        getMenuInflater().inflate(R.menu.menu, menu);

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.add_record) {

            Intent addMenu = new Intent(this, AddCountryActivity.class);

            startActivity(addMenu);

            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}