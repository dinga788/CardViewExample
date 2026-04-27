package com.example.cardviewexample;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<Country> countries = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        setInitialData();

        RecyclerView recyclerView = findViewById(R.id.list);
        CountryAdapter adapter = new CountryAdapter(this, countries);
        recyclerView.setAdapter(adapter);
    }

    private void setInitialData() {
        countries.add(new Country("Россия", "Москва", R.drawable.russia));
        countries.add(new Country("США", "Вашингтон", R.drawable.usa));
        countries.add(new Country("Китай", "Пекин", R.drawable.china));
        countries.add(new Country("Япония", "Токио", R.drawable.japan));
        countries.add(new Country("Германия", "Берлин", R.drawable.germany));
        countries.add(new Country("Индия", "Нью-Дели", R.drawable.india));
        countries.add(new Country("Франция", "Париж", R.drawable.france));
        countries.add(new Country("Великобритания", "Лондон", R.drawable.uk));
        countries.add(new Country("Бразилия", "Бразилиа", R.drawable.brazil));
        countries.add(new Country("Канада", "Оттава", R.drawable.canada));
    }
}