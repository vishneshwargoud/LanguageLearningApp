package com.example.languagelearningapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class QuizActivity extends AppCompatActivity {

    TextView txtQuestion;
    Button btnAnswer1, btnAnswer2, btnAnswer3;
    Button btnNextQuestion, btnExitQuiz;

    String[] questions = {
            "What is the translation of Hello?",
            "What is the translation of Thank You?",
            "What is the translation of Goodbye?"
    };

    String[][] options = {
            {"Hola", "Gracias", "Adios"},
            {"Hola", "Gracias", "Por Favor"},
            {"Gracias", "Adios", "Hola"}
    };

    int[] correctAnswer = {0, 1, 1};

    int currentQuestion = 0;
    int score = 0;
    boolean answered = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        txtQuestion = findViewById(R.id.txtQuestion);
        btnAnswer1 = findViewById(R.id.btnAnswer1);
        btnAnswer2 = findViewById(R.id.btnAnswer2);
        btnAnswer3 = findViewById(R.id.btnAnswer3);
        btnNextQuestion = findViewById(R.id.btnNextQuestion);
        btnExitQuiz = findViewById(R.id.btnExitQuiz);

        loadQuestion();

        btnAnswer1.setOnClickListener(v -> checkAnswer(0));
        btnAnswer2.setOnClickListener(v -> checkAnswer(1));
        btnAnswer3.setOnClickListener(v -> checkAnswer(2));

        btnNextQuestion.setOnClickListener(v -> {
            currentQuestion++;

            if (currentQuestion < questions.length) {
                loadQuestion();
            } else {
                txtQuestion.setText(
                        "Quiz Finished!\nScore: " +
                                score + "/" + questions.length);

                btnAnswer1.setEnabled(false);
                btnAnswer2.setEnabled(false);
                btnAnswer3.setEnabled(false);
                btnNextQuestion.setEnabled(false);
            }
        });

        btnExitQuiz.setOnClickListener(v -> finish());
    }

    private void loadQuestion() {

        answered = false;

        txtQuestion.setText(questions[currentQuestion]);

        btnAnswer1.setText(options[currentQuestion][0]);
        btnAnswer2.setText(options[currentQuestion][1]);
        btnAnswer3.setText(options[currentQuestion][2]);
    }

    private void checkAnswer(int selected) {

        if (answered) return;

        answered = true;

        if (selected == correctAnswer[currentQuestion]) {
            score++;
            Toast.makeText(this,
                    "Correct!",
                    Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this,
                    "Wrong!",
                    Toast.LENGTH_SHORT).show();
        }
    }
}