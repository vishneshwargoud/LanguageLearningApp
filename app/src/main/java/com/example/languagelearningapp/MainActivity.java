package com.example.languagelearningapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    TextView txtWord, txtTranslation, txtPronunciation;
    Button btnNext, btnPrevious, btnQuiz;

    ArrayList<Lesson> lessons = new ArrayList<>();
    int currentIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtWord = findViewById(R.id.txtWord);
        txtTranslation = findViewById(R.id.txtTranslation);
        txtPronunciation = findViewById(R.id.txtPronunciation);

        btnNext = findViewById(R.id.btnNext);
        btnPrevious = findViewById(R.id.btnPrevious);
        btnQuiz = findViewById(R.id.btnQuiz);

        lessons.add(new Lesson("Hello", "Hola", "Ho-la"));
        lessons.add(new Lesson("Thank You", "Gracias", "Gra-see-as"));
        lessons.add(new Lesson("Goodbye", "Adios", "A-dee-os"));
        lessons.add(new Lesson("Please", "Por Favor", "Por Fa-vor"));

        displayLesson();

        btnNext.setOnClickListener(v -> {
            currentIndex = (currentIndex + 1) % lessons.size();
            displayLesson();
        });

        btnPrevious.setOnClickListener(v -> {
            currentIndex = (currentIndex - 1 + lessons.size()) % lessons.size();
            displayLesson();
        });

        btnQuiz.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, QuizActivity.class);
            startActivity(intent);
        });
    }

    private void displayLesson() {
        Lesson lesson = lessons.get(currentIndex);

        txtWord.setText("Word: " + lesson.word);
        txtTranslation.setText("Translation: " + lesson.translation);
        txtPronunciation.setText("Pronunciation: " + lesson.pronunciation);
    }
}