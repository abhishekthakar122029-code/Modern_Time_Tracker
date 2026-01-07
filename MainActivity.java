package com.androidtt;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import org.eazegraph.lib.charts.PieChart;
import org.eazegraph.lib.models.PieModel;

public class MainActivity extends AppCompatActivity {

    PieChart pieChart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 🔹 Connect PieChart
        pieChart = findViewById(R.id.piechart);

        // 🔹 Add Pie Data (ensure colors are visible!)
        pieChart.addPieSlice(new PieModel("Study", 40, getResources().getColor(R.color.mintgreen)));
        pieChart.addPieSlice(new PieModel("Exercise", 30, getResources().getColor(R.color.titiles)));
        pieChart.addPieSlice(new PieModel("Sleep", 30, getResources().getColor(R.color.white))); // must contrast background

        // 🔹 Start animation
        pieChart.startAnimation();
    }
}
