package com.example.zycieaplikacji;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
private TextView textViewPunkty;
private ImageButton imageButtonGora;
private ImageButton imageButtonDol;
private int punkty;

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

        textViewPunkty = findViewById(R.id.texrViewPunkty);
        imageButtonDol = findViewById(R.id.imageButton2);
        imageButtonGora = findViewById(R.id.imageButton);

        Log.i("CZAS_ZYCIA","Wywolano onCreate");

        if(savedInstanceState != null){
            punkty = savedInstanceState.getInt("PUNKTY");
            textViewPunkty.setText((String.valueOf(punkty)));
        }
        imageButtonGora.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        punkty++;
                        textViewPunkty.setText(String.valueOf(punkty));
                    }
                }
        );
        imageButtonDol.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        punkty--;
                        textViewPunkty.setText(String.valueOf(punkty));
                    }
                }
        );
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.i("CZAS_ZYCIA","Wywolano onRestart");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.i("CZAS_ZYCIA","Wywolano onDestroy");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.i("CZAS_ZYCIA","Wywolano onStop");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.i("CZAS_ZYCIA","Wywolano onPause");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.i("CZAS_ZYCIA","Wywolano onReszum");
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.i("CZAS_ZYCIA","Wywolano onStart");
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        Log.i("CZAS_ZYCIA","Wywolano onState");
        outState.putInt("PUNKTY",punkty);
    }
}