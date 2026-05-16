package com.example.unitconvert;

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

public class MainActivity extends AppCompatActivity {

    //declaring the widgets
    EditText edittext;
    TextView textView, textView2, textView4, valueofPounds;
    Button button;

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

        //instating the widgets
        //to the input value when we enter usng findviewbyid(r.id.textview)

        textView = findViewById(R.id.textView);
        textView2 = findViewById(R.id.textView2);
        textView4 = findViewById(R.id.textView4);
        valueofPounds = findViewById(R.id.valueofPounds);
        edittext = findViewById(R.id.editTextNumber);
        button = findViewById(R.id.button);

        //Adding A Click event for Button(Executing the convert method when we clicked)

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //calling Convert from kilo to pounds
                ConvertFromKilotoPound();
            }
        });
    }

    private void ConvertFromKilotoPound() {
        //this method will convert value you enter in edit text from kilo to pound

        String valueEnterinKilo = edittext.getText().toString();

        //convert string to number;
        Double kilo = Double.parseDouble(valueEnterinKilo);

        //covert kilo to pound formulae
        double pound = kilo * 2.205;

        //display the pound value

        valueofPounds.setText("" + pound);
    }


}