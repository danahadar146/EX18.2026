package com.example.ex182026;

/**
 * @author      Dana Hadar dh2184@bs.amalnet.k12.il
 * @version     1.0
 * @since       27/12/2026
 * MainActivity allows the user to plan a night out using four buttons that open
 * configured AlertDialogs. It displays the app title, a summary text of the user's
 * choices, and includes an options menu to navigate to the credits screen.
 */

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    AlertDialog.Builder adb;
    final String[] optionsPlaces = {"Show", "Restaurant", "Movie", "Late night walk"};
    final String[] optionsFood = {"Popcorn", "Bottels of water", "Chocolate bars", "Sandwiches"};
    boolean[] checkedSnacks = {false, false, false, false};
    String selectedActivity = "";
    String selectedSnacks = "";
    Button btn1;
    Button btn2;
    Button btn3;
    Button btn4;
    TextView tv1;
    TextView tv2;
    ConstraintLayout mainLayout;

    /**
     * Inflates the options menu for the activity.
     *
     * @param menu The options menu in which items are placed.
     * @return true for the menu to be displayed; if false it will not be shown.
     */
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        getMenuInflater().inflate(R.menu.main, menu);

        return super.onCreateOptionsMenu(menu);
    }

    /**
     * Handles item selections from the options menu (navigates to the credits screen).
     *
     * @param item The menu item that was selected.
     * @return true if the selection was handled.
     */
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menuCred) {
            Intent si = new Intent(this, MainActivity2.class);
            startActivity(si);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    /**
     * Initializes the activity, sets the layout, and links UI components.
     *
     * @param savedInstanceState If the activity is being re-initialized after
     *                           previously being shut down, this Bundle contains the data.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        tv1 = findViewById(R.id.tv1);
        tv2 = findViewById(R.id.tv2);
        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);
        btn4 = findViewById(R.id.btn4);
        mainLayout = findViewById(R.id.mainLayout);

    }

    /**
     * Opens an AlertDialog allowing the user to choose a night out activity.
     *
     * @param view The button that was clicked.
     */
    public void chooseActivity(View view) {
        adb = new AlertDialog.Builder(this);
        adb.setTitle("Choose an activity");
        adb.setCancelable(false);

        adb.setItems(optionsPlaces, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                tv2.setText("Selected: " + optionsPlaces[which]);

                if (which == 0) { // Show
                    mainLayout.setBackgroundColor(Color.parseColor("RED"));
                } else if (which == 1) { // Restaurant
                    mainLayout.setBackgroundColor(Color.parseColor("YELLOW"));
                } else if (which == 2) { // Movie
                    mainLayout.setBackgroundColor(Color.parseColor("GREEN"));
                } else if (which == 3) { // Late night walk
                    mainLayout.setBackgroundColor(Color.parseColor("BLUE"));
                }
            }
        });

        AlertDialog ad = adb.create();
        ad.show();
    }

    /**
     * Opens a multi-choice AlertDialog allowing the user to choose food items.
     *
     * @param view The button that was clicked.
     */
    public void chooseFood(View view) {
        adb = new AlertDialog.Builder(this);
        adb.setTitle("Choose what food to bring");
        adb.setCancelable(false);

        adb.setMultiChoiceItems(optionsFood, checkedSnacks, new DialogInterface.OnMultiChoiceClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which, boolean isChecked) {
                checkedSnacks[which] = isChecked;
            }
        });

        adb.setPositiveButton("Confirm", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                selectedSnacks = "";
                for (int i = 0; i < optionsFood.length; i++) {
                    if (checkedSnacks[i]) {
                        if (!selectedSnacks.isEmpty()) {
                            selectedSnacks += ", ";
                        }
                        selectedSnacks += optionsFood[i];
                    }
                }
                updateSummary();
            }
        });

        adb.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });

        AlertDialog ad = adb.create();
        ad.show();
    }
    /**
     * Opens an AlertDialog containing an EditText for the user to enter their name.
     * Displays a Toast greeting with the entered name upon clicking "Confirm".
     *
     * @param view The button that was clicked.
     */
    public void personalMessage(View view) {
        adb = new AlertDialog.Builder(this);
        adb.setTitle("Personal Message");
        adb.setMessage("Please enter your name:");
        adb.setCancelable(false);

        final EditText etName = new EditText(this);
        etName.setHint("Your name");
        adb.setView(etName);

        adb.setPositiveButton("Confirm", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String name = etName.getText().toString();
                if (!name.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Enjoy your night out, " + name + "!", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(MainActivity.this, "Enjoy your night out!", Toast.LENGTH_LONG).show();
                }
            }
        });

        adb.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });

        AlertDialog ad = adb.create();
        ad.show();
    }
    /**
     * Opens a confirmation AlertDialog asking the user if they want to reset all choices.
     * Upon confirmation, resets the background color to white, clears the summary text
     * and saved selections, and displays a Toast notification.
     *
     * @param view The button that was clicked.
     */
    public void resetPlan(View view) {
        adb = new AlertDialog.Builder(this);
        adb.setTitle("Reset Plan");
        adb.setMessage("Are you sure you want to reset all your choices?");
        adb.setCancelable(false);

        adb.setPositiveButton("Confirm", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {

                mainLayout.setBackgroundColor(Color.WHITE);

                selectedActivity = "";
                selectedSnacks = "";
                for (int i = 0; i < checkedSnacks.length; i++) {
                    checkedSnacks[i] = false;
                }

                tv2.setText("");

                Toast.makeText(MainActivity.this, "All choices have been reset", Toast.LENGTH_SHORT).show();
            }
        });

        adb.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });

        AlertDialog ad = adb.create();
        ad.show();
    }
    /**
     * Updates the summary TextView (tv2) with the currently selected activity and snacks.
     */
    private void updateSummary() {
        tv2.setText("Activity: " + selectedActivity + "\nSnacks: " + selectedSnacks);
    }
}