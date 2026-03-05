package com.example.listycitylab3;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.ListenerRegistration;
import com.google.firebase.firestore.QueryDocumentSnapshot;

public class MainActivity extends AppCompatActivity {

    private ArrayList<City> dataList;
    private ListView cityList;
    private ArrayAdapter<City> cityAdapter;

    private FirebaseFirestore db;
    private CollectionReference citiesRef;
    private ListenerRegistration citiesListener;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dataList = new ArrayList<>();
        cityList = findViewById(R.id.city_list);
        cityList.setEmptyView(findViewById(R.id.empty_view));
        cityAdapter = new ArrayAdapter<>(this, R.layout.content, dataList);
        cityList.setAdapter(cityAdapter);

        FloatingActionButton addCityFab = findViewById(R.id.fab_add_city);
        addCityFab.setOnClickListener(v -> showAddCityDialog());

        db = FirebaseFirestore.getInstance();
        citiesRef = db.collection("cities");
        citiesListener = citiesRef.addSnapshotListener((value, error) -> {
            if (error != null) {
                Log.e("Firestore", error.toString());
                return;
            }

            dataList.clear();
            if (value != null) {
                Log.d("Firestore", "cities snapshot size=" + value.size());
                for (QueryDocumentSnapshot snapshot : value) {
                    String name = snapshot.getString("name");
                    String province = snapshot.getString("province");

                    if (name == null || name.trim().isEmpty()) {
                        continue;
                    }

                    dataList.add(new City(name, province == null ? "" : province));
                }
            }
            cityAdapter.notifyDataSetChanged();
        });

        cityList.setOnItemClickListener((parent, view, position, id) -> {
            City city = dataList.get(position);

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Edit City");

            LinearLayout layout = new LinearLayout(this);
            layout.setOrientation(LinearLayout.VERTICAL);
            int padding = (int) (16 * getResources().getDisplayMetrics().density);
            layout.setPadding(padding, padding, padding, padding);

            EditText nameInput = new EditText(this);
            nameInput.setHint("City name");
            nameInput.setText(city.getName());
            layout.addView(nameInput);

            EditText provinceInput = new EditText(this);
            provinceInput.setHint("Province");
            provinceInput.setText(city.getProvince());
            layout.addView(provinceInput);

            builder.setView(layout);
            builder.setPositiveButton("Save", (dialog, which) -> {
                String newName = nameInput.getText().toString().trim();
                String newProvince = provinceInput.getText().toString().trim();
                String oldName = city.getName();

                if (newName.isEmpty()) {
                    Toast.makeText(this, "City name cannot be empty", Toast.LENGTH_SHORT).show();
                    return;
                }

                City updatedCity = new City(newName, newProvince);

                if (!oldName.equals(newName)) {
                    citiesRef.document(oldName).delete();
                }
                citiesRef.document(newName).set(updatedCity);
            });
            builder.setNeutralButton("Delete", (dialog, which) -> deleteCity(city));
            builder.setNegativeButton("Cancel", null);
            builder.show();
        });

        cityList.setOnItemLongClickListener((parent, view, position, id) -> {
            City city = dataList.get(position);
            new AlertDialog.Builder(this)
                    .setTitle("Delete City")
                    .setMessage("Delete " + city.getName() + "?")
                    .setPositiveButton("Delete", (dialog, which) -> deleteCity(city))
                    .setNegativeButton("Cancel", null)
                    .show();
            return true;
        });
    }

    private void showAddCityDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Add City");

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        int padding = (int) (16 * getResources().getDisplayMetrics().density);
        layout.setPadding(padding, padding, padding, padding);

        EditText nameInput = new EditText(this);
        nameInput.setHint("City name");
        layout.addView(nameInput);

        EditText provinceInput = new EditText(this);
        provinceInput.setHint("Province");
        layout.addView(provinceInput);

        builder.setView(layout);
        builder.setPositiveButton("Add", (dialog, which) -> {
            String name = nameInput.getText().toString().trim();
            String province = provinceInput.getText().toString().trim();

            if (name.isEmpty()) {
                Toast.makeText(this, "City name cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }

            addCity(new City(name, province));
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    public void addCity(City city) {
        DocumentReference docRef = citiesRef.document(city.getName());
        docRef.set(city);
    }

    private void deleteCity(City city) {
        if (city == null || city.getName() == null || city.getName().trim().isEmpty()) {
            return;
        }
        citiesRef.document(city.getName()).delete();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (citiesListener != null) {
            citiesListener.remove();
            citiesListener = null;
        }
    }
}
