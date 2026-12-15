package org.schoolbaltimoreEL;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {

    // Declare
    SharedPreferences myEL;
    SharedPreferences.Editor myEditor;
    final String spFileName = "org.schoolbaltimoreEL.quizzappEL";
    EditText nameET;
    Button startquizzBTN;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        nameET = findViewById(R.id.nameET);
        startquizzBTN = findViewById(R.id.startquizzBTN);

        myEL = getSharedPreferences(spFileName, MODE_PRIVATE);
        myEditor = myEL.edit();

        startquizzBTN.setOnClickListener(v -> {

            String name = nameET.getText().toString();

            if (name.isEmpty()) {

                Toast.makeText(
                        WelcomeActivity.this,
                        "Type your name first",
                        Toast.LENGTH_SHORT
                ).show();

            } else {


                myEditor.putString("PLAYER_NAME", name);

                myEditor.apply();

                Intent intent = new Intent(
                        WelcomeActivity.this,
                        MainActivity.class
                );

                startActivity(intent);
            }
        });
    }
}
