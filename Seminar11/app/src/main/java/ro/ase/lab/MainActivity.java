package ro.ase.lab;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    public static final String NUME_FISIER = "produse.txt";
    public static final String NUME_PREFS = "setari";
    public static final String CHEIE_MAGAZIN = "magazin";
    public static final String CHEIE_TVA = "tva";

    private ListView lvProduse;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lvProduse = findViewById(R.id.lvProduse);
        Button btnScrie = findViewById(R.id.btnScrie);
        Button btnCiteste = findViewById(R.id.btnCiteste);
        Button btnDeschide = findViewById(R.id.btnDeschide);

        btnScrie.setOnClickListener(v -> scrieProduse());
        btnCiteste.setOnClickListener(v -> citesteProduse());
        btnDeschide.setOnClickListener(v -> {
            salveazaConstante();
            startActivity(new Intent(MainActivity.this, PreluareConfigActivity.class));
        });
    }

    private void scrieProduse() {
        List<Produs> produse = new ArrayList<>();
        produse.add(new Produs("Laptop", 3500));
        produse.add(new Produs("Telefon", 2200));

        try (FileOutputStream fos = openFileOutput(NUME_FISIER, Context.MODE_PRIVATE);
             OutputStreamWriter writer = new OutputStreamWriter(fos)) {
            for (Produs p : produse) {
                writer.write(p.writeInFile() + "\n");
            }
            Toast.makeText(this, "Produse scrise in fisier", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            Toast.makeText(this, "Eroare la scriere", Toast.LENGTH_SHORT).show();
        }
    }

    private void citesteProduse() {
        List<Produs> produse = new ArrayList<>();

        try (FileInputStream fis = openFileInput(NUME_FISIER);
             BufferedReader reader = new BufferedReader(new InputStreamReader(fis))) {
            String linie;
            while ((linie = reader.readLine()) != null) {
                String[] parti = linie.split(",");
                produse.add(new Produs(parti[0], Double.parseDouble(parti[1])));
            }
        } catch (IOException e) {
            Toast.makeText(this, "Fisierul nu exista. Apasa intai Scrie.", Toast.LENGTH_SHORT).show();
            return;
        }

        ArrayAdapter<Produs> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_list_item_1, produse);
        lvProduse.setAdapter(adapter);
    }

    private void salveazaConstante() {
        SharedPreferences prefs = getSharedPreferences(NUME_PREFS, MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString(CHEIE_MAGAZIN, "Magazin ASE");
        editor.putInt(CHEIE_TVA, 19);
        editor.apply();
    }
}