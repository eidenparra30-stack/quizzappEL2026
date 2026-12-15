package org.schoolbaltimoreEL;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {

    // Declare
    EditText nameET;
    Button startquizzBTN;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        nameET = findViewById(R.id.nameET);
        startquizzBTN = findViewById(R.id.startquizzBTN);

        startquizzBTN.setOnClickListener(v -> {

            String name = nameET.getText().toString();

            if (name.isEmpty()) {

                Toast.makeText(
                        WelcomeActivity.this,
                        "Type your name first",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                Intent intent = new Intent(
                        WelcomeActivity.this,
                        MainActivity.class
                );

                intent.putExtra("NAME_KEY", name);

                startActivity(intent);
            }
        });
    }
}
