package com.example.ex182026;

/**
 * @author      Dana Hadar dh2184@bs.amalnet.k12.il
 * @version     1.0
 * @since       27/12/2026
 * MainActivity allows the user to plan a night out using four buttons that open
 * configured AlertDialogs. It displays the app title, a summary text of the user's
 * choices, and includes an options menu to navigate to the credits screen.
 */

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

    }
}