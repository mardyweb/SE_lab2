package com.example.listycity;

import android.os.Bundle;
import android.text.InputType;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    ListView cityList; //listview is a scrollable list of items on the screen (its an android class, doesnt store data itself)
    ArrayAdapter<String> cityAdapter; //acts as the bridge linking listview and arraylist
    ArrayList<String> dataList; //array to store data in memory

    Button addButton; //button is an android class
    Button deleteButton;

    int selectedCityIndex = -1;

    //onCreate is the first method android calls when screen is created
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main); //created button/listview objects in memory

        //finding view with an id in xml + storing a reference to it:
        cityList=findViewById(R.id.city_list);
        addButton = findViewById(R.id.add_button);
        deleteButton = findViewById(R.id.delete_button);

        //behavior of buttons + functions that are called when they are clicked
        addButton.setOnClickListener(v -> showAddCityDialog());
        deleteButton.setOnClickListener(v -> deleteSelectedCity());

        //creating a java array and the array list:
        String []cities = {"Edmonton", "Moscow", "Sydney", "Berlin", "Vienna", "Tokyo", "Beijing", "Osaka", "New Dehli", "Islamabad", "Lahore", "Karachi", "Multan"};
        dataList = new ArrayList<>();
        dataList.addAll(Arrays.asList(cities));

        //adapter is the bridge
        cityAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_activated_1, dataList);
        cityList.setAdapter(cityAdapter); //allows cities to appear on the screen

        //only one item can be selected at a time:
        cityList.setChoiceMode(ListView.CHOICE_MODE_SINGLE);

        //runs when a city is tapped:
        cityList.setOnItemClickListener((parent, view, position, id) -> {
            selectedCityIndex = position;               // save which city was tapped
            cityList.setItemChecked(position, true); // show highlight
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    //helper for adding a city
    private void showAddCityDialog() {

        //create input box on screen (EditText is an android ui element):
        EditText input = new EditText(this);
        input.setHint("Enter city name");
        input.setInputType(InputType.TYPE_CLASS_TEXT);

        //alertdialog is an android popup:
        new AlertDialog.Builder(this)
                .setTitle("Add City")
                .setView(input) //adds a button called confirm and then runs this code when its clicked:
                .setPositiveButton("CONFIRM", (dialog, which) -> {
                    String newCity = input.getText().toString().trim();

                    if (newCity.isEmpty()) {
                        Toast.makeText(this, "City name cannot be empty", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    dataList.add(newCity);
                    //data changes so this redraws listview:
                    cityAdapter.notifyDataSetChanged();

                    //resetting selectedcity to none just in case:
                    cityList.clearChoices();
                    selectedCityIndex = -1;
                })
                .setNegativeButton("CANCEL", null)
                .show();
    }


    //function for delete button:
    private void deleteSelectedCity() {
        if (selectedCityIndex == -1) {
            Toast.makeText(this, "Tap a city first to select it", Toast.LENGTH_SHORT).show();
            return;
        }

        //remove city+refresh list:
        dataList.remove(selectedCityIndex);
        cityAdapter.notifyDataSetChanged();

        //to avoid deleting the wrong city:
        cityList.clearChoices();
        selectedCityIndex = -1;
    }


}