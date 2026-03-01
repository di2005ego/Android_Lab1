package com.diegoapps.firstlab;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private RadioGroup cityGroup;
    private RadioGroup periodGroup;
    private Button openButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cityGroup = findViewById(R.id.cityGroup);
        periodGroup = findViewById(R.id.periodGroup);
        openButton = findViewById(R.id.openButton);

        openButton.setOnClickListener(v -> openWeather());
    }

    private void openWeather() {

        int selectedCity = cityGroup.getCheckedRadioButtonId();
        int selectedPeriod = periodGroup.getCheckedRadioButtonId();

        if (selectedCity == -1 || selectedPeriod == -1) {
            Toast.makeText(this, "Выберите город и период", Toast.LENGTH_SHORT).show();
            return;
        }

        String cityUrl = "";
        String periodUrl = "";

        // Выбор города
        if (selectedCity == R.id.moscow) {
            cityUrl = "moscow-4368";
        } else if (selectedCity == R.id.nizhny) {
            cityUrl = "nizhny-novgorod-4355";
        } else if (selectedCity == R.id.saransk) {
            cityUrl = "saransk-4401";
        } else if (selectedCity == R.id.spb) {
            cityUrl = "sankt-peterburg-4079";
        } else if (selectedCity == R.id.ekb) {
            cityUrl = "yekaterinburg-4517";
        } else if (selectedCity == R.id.penza) {
            cityUrl = "penza-4445";
        }

        // Выбор периода
        if (selectedPeriod == R.id.now) {
            periodUrl = "/now/";
        } else if (selectedPeriod == R.id.today) {
            periodUrl = "/";
        } else if (selectedPeriod == R.id.tomorrow) {
            periodUrl = "/tomorrow/";
        } else if (selectedPeriod == R.id.threeDays) {
            periodUrl = "/3-days/";
        } else if (selectedPeriod == R.id.tenDays) {
            periodUrl = "/10-days/";
        } else if (selectedPeriod == R.id.twoWeeks) {
            periodUrl = "/2-weeks/";
        }

        String fullUrl = "https://www.gismeteo.ru/weather-" + cityUrl + periodUrl;

        Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(fullUrl));
        startActivity(browserIntent);
    }
}