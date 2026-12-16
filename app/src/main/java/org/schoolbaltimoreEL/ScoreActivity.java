package org.schoolbaltimoreEL;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class ScoreActivity extends AppCompatActivity {

    Intent incoming;
    int numQ;
    int score;
    TextView scoreDisplayTextView;
    TextView nameTV;
    Button SendEmailBTN;
    Button restartbutton;
    Button leaderBTN;
    SharedPreferences myEL;
    final String spFileName = "org.schoolbaltimoreEL.quizzappEL";
    String playerName;
    FirebaseDatabase database;
    DatabaseReference myRef;
    HighScoreEntry highScore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_score);

        scoreDisplayTextView = findViewById(R.id.finalScoreTV);
        nameTV = findViewById(R.id.nameTV);

        SendEmailBTN = findViewById(R.id.SendEmailBTN);
        restartbutton = findViewById(R.id.restartBTN);
        leaderBTN = findViewById(R.id.leaderBTN);

        // Shared Preferences
        myEL = getSharedPreferences(spFileName, MODE_PRIVATE);

        playerName = myEL.getString("PLAYER_NAME", "Player");

        nameTV.setText(playerName);

        numQ = 0;
        score = 0;

        incoming = getIntent();

        numQ = incoming.getIntExtra("TOTAL_KEY", 0);
        score = incoming.getIntExtra("SCORE_KEY", 0);

        scoreDisplayTextView.setText(
                getString(R.string.score) + score + "/" + numQ
        );


        // Send score by email
        SendEmailBTN.setOnClickListener(v -> {

            String[] addresses = {"eidenparra30@gmail.com"};
            String subject = "planet Quiz Score";

            String body = playerName +
                    " score is " +
                    score + "/" + numQ;

            composeEmail(addresses, subject, body);
        });


        leaderBTN.setOnClickListener(v -> {

            database = FirebaseDatabase.getInstance();

            highScore = new HighScoreEntry(score, playerName);

            myRef = database.getReference("highScore");

            myRef.push().setValue(highScore);
        });


        // Restart quiz
        restartbutton.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            ScoreActivity.this,
                            MainActivity.class
                    );

            startActivity(intent);
        });
    }


    public void composeEmail(
            String[] addresses,
            String subject,
            String body) {

        Intent intent =
                new Intent(Intent.ACTION_SENDTO);

        intent.setData(Uri.parse("mailto:"));

        intent.putExtra(
                Intent.EXTRA_EMAIL,
                addresses
        );

        intent.putExtra(
                Intent.EXTRA_SUBJECT,
                subject
        );

        intent.putExtra(
                Intent.EXTRA_TEXT,
                body
        );

        startActivity(intent);
    }
}