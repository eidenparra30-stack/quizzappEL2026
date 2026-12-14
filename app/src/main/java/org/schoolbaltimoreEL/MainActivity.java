package org.schoolbaltimoreEL;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_SCORE = "USER_SCORE";
    private Boolean selectedAnswer = null;
    private int score = 0;

    Question q1;
    Question q2;
    Question q3;
    Question q4;
    Question q5;
    Question q6;
    Question q7;
    Question q8;
    Question q9;
    Question q10;

    Question[] tenQuestions;
    int currentQuestion = 0;

    TextView questionTV;
    Button trueBTN;
    Button falseBTN;
    Button submitBTN;
    Button HintBTN;
    Button previousBTN;
    // Timer
    TextView timerTV;
    CountDownTimer timer;
    boolean timerStarted = false;

    // File Storage
    String previousAnswers = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        q1 = new Question(getString(R.string.earth),true, "https://science.nasa.gov/solar-system/");
        q2 = new Question(getString(R.string.triangle),false,"https://www.mathsisfun.com/triangle.html");
        q3 = new Question(getString(R.string.Water),true, "https://www.usgs.gov/special-topics/water-science-school");
        q4 = new Question(getString(R.string.Dogs),false,"https://kids.nationalgeographic.com/animals/mammals/facts/domestic-dog");
        q5 = new Question(getString(R.string.France),true, "https://kids.nationalgeographic.com/geography/countries/article/france");
        q6 = new Question(getString(R.string.hour), true, "https://www.mathsisfun.com/measure/time.html");
        q7 = new Question(getString(R.string.hearts),false,"https://kidshealth.org/en/kids/heart.html");
        q8 = new Question(getString(R.string.Plants),true,"https://kids.nationalgeographic.com/nature/article/photosynthesis");
        q9 = new Question(getString(R.string.Basketball),false, "https://www.britannica.com/sports/basketball");
        q10 = new Question(getString(R.string.Pacific),true,"https://oceanservice.noaa.gov/facts/biggestocean.html");

        tenQuestions = new Question[] {q1,q2,q3,q4,q5,q6,q7,q8,q9,q10};

        questionTV = findViewById(R.id.questionTV);
        trueBTN = findViewById(R.id.True);
        falseBTN = findViewById(R.id.False);
        submitBTN = findViewById(R.id.submitBTN);
        HintBTN = findViewById(R.id.hintBTN);
        timerTV = findViewById(R.id.timerTV);
        previousBTN = findViewById(R.id.previousBTN);

        displayCurrentQuestion();

        trueBTN.setOnClickListener(v -> {

            if (!timerStarted) {
                timerStarted = true;
                startTimer();
            }

            selectedAnswer = true;

            // Show if the answer is correct or wrong
            if (selectedAnswer.equals(tenQuestions[currentQuestion].getCorrectAnswer())) {
                Toast.makeText(this,R.string.correct_toast,Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this,R.string.wrong_toast,Toast.LENGTH_SHORT).show();
            }
        });

        falseBTN.setOnClickListener(v -> {

            if (!timerStarted) {
                timerStarted = true;
                startTimer();
            }

            selectedAnswer = false;

            // Show if the answer is correct or wrong
            if (selectedAnswer.equals(tenQuestions[currentQuestion].getCorrectAnswer())) {
                Toast.makeText(this,R.string.correct_toast,Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this,R.string.wrong_toast,Toast.LENGTH_SHORT).show();
            }
        });

        submitBTN.setOnClickListener(v -> {

            if (selectedAnswer == null) {
                Toast.makeText(this,R.string.choose_answer,Toast.LENGTH_SHORT).show();
                return;
            }

            // Update score without showing a Toast
            if (selectedAnswer.equals(tenQuestions[currentQuestion].getCorrectAnswer())) {
                score++;
            }

            // Collect previous answers
            previousAnswers += (currentQuestion + 1) + ". "
                    + tenQuestions[currentQuestion].getQuestionPrompt()
                    + "Your answer: " + selectedAnswer
                    + "Correct answer: "
                    + tenQuestions[currentQuestion].getCorrectAnswer()
                    + "Result: "
                    + (selectedAnswer.equals(tenQuestions[currentQuestion].getCorrectAnswer())
                    ? "Correct" : "Incorrect")
                    + "\n\n";

            currentQuestion++;
            selectedAnswer = null;

            if (currentQuestion < tenQuestions.length) {
                displayCurrentQuestion();
            } else {
                finishQuiz();
            }
        });


        previousBTN.setOnClickListener(v -> {

            if (currentQuestion > 0) {

                currentQuestion--;

                selectedAnswer = null;

                displayCurrentQuestion();
            }
        });

        HintBTN.setOnClickListener(v -> {
            String websiteUrl = tenQuestions[currentQuestion].getHintLink();
            Intent intent = new Intent(Intent.ACTION_VIEW,Uri.parse(websiteUrl));
            startActivity(intent);
        });
    }

    private void displayCurrentQuestion() {

        String questionText = (currentQuestion + 1) + ". "
                + tenQuestions[currentQuestion].getQuestionPrompt();

        questionTV.setText(questionText);

        if (currentQuestion == tenQuestions.length - 1) {
            submitBTN.setText(getString(R.string.btn_see_score));
        } else {
            submitBTN.setText(getString(R.string.btn_submit));
        }
    }

    // 15-minute timer
    private void startTimer() {

        timer = new CountDownTimer(300000, 1000) {

            @Override
            public void onTick(long millisUntilFinished) {

                long minutes = millisUntilFinished / 60000;
                long seconds = (millisUntilFinished % 60000) / 1000;

                timerTV.setText(
                        String.format("%02d:%02d", minutes, seconds)
                );
            }

            @Override
            public void onFinish() {

                timerTV.setText("00:00");
            }
        };

        timer.start();{
        }
    }
    // Save previous answers
    private void saveAnswers() {

        try (FileOutputStream file = openFileOutput("answers.txt", MODE_PRIVATE)) {

            file.write(previousAnswers.getBytes(StandardCharsets.UTF_8));

        } catch (IOException e) {

            Toast.makeText(this,"Error saving answers",Toast.LENGTH_SHORT).show();
        }
    }

    // Open ScoreActivity
    private void finishQuiz() {

        if (timer != null) {
            timer.cancel();
        }

        saveAnswers();

        Intent intent = new Intent(MainActivity.this,ScoreActivity.class);
        intent.putExtra("SCORE_KEY",score);
        intent.putExtra("TOTAL_KEY",tenQuestions.length);
        startActivity(intent);
        finish();
    }

    @Override
    protected void onDestroy() {

        if (timer != null) {
            timer.cancel();
        }

        super.onDestroy();
    }
}

