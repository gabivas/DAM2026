package ro.ase.lab;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class PreluareConfigActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_preluare_config);

        TextView tvConstante = findViewById(R.id.tvConstante);

        SharedPreferences prefs = getSharedPreferences(MainActivity.NUME_PREFS, MODE_PRIVATE);
        String magazin = prefs.getString(MainActivity.CHEIE_MAGAZIN, "necunoscut");
        int tva = prefs.getInt(MainActivity.CHEIE_TVA, 0);

        tvConstante.setText("Magazin: " + magazin + "\nTVA: " + tva + "%");
    }
}