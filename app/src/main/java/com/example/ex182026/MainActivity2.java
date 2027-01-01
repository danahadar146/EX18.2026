package com.example.ex182026;

/**
 * @author      Dana Hadar dh2184@bs.amalnet.k12.il
 * @version     1.0
 * @since       27/12/2026
 * MainActivity2 displays the credits screen with information about the app
 * and provides a button to return to the main screen.
 */

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * MainActivity2 displays the credits screen with information about the app
 * and provides a button to return to the main screen.
 */
public class MainActivity2 extends AppCompatActivity {
    TextView tvCredits;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
        btnBack = findViewById(R.id.btnBack);
        tvCredits = findViewById(R.id.tvCredits);
    }


    /**
     * Closes the credits screen and returns to MainActivity.
     *
     * @param view The button that was clicked.
     */
    public void goBack(View view) {
        finish();
    }
}