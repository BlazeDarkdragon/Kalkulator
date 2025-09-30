package com.example.kalkulator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {


    public double Zapisany=0;
    public double wynik = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void wynik(View view) {
        EditText editText = findViewById(R.id.pole);
        String input = editText.getText().toString();

        try {

            if (input.contains("+")) {
                String[] parts = input.split("\\+");
                wynik = Double.parseDouble(parts[0]) + Double.parseDouble(parts[1]);
            } else if (input.contains("-")) {
                String[] parts = input.split("-");
                wynik = Double.parseDouble(parts[0]) - Double.parseDouble(parts[1]);
            } else if (input.contains("x") || input.contains("*")) {
                String[] parts = input.split("[x*]");
                wynik = Double.parseDouble(parts[0]) * Double.parseDouble(parts[1]);
            } else if (input.contains(":")) {
                String[] parts = input.split(":");
                double dzielnik = Double.parseDouble(parts[1]);
                if (dzielnik == 0) {
                    editText.setText("0 (niepodzielne)");
                    return;
                }
                wynik = Double.parseDouble(parts[0]) / dzielnik;
            } else {
                editText.setText("Błąd (brak działań)");
                return;
            }

            editText.setText(String.valueOf(wynik));

        } catch (Exception e) {
            editText.setText("Błąd (wyjątek)");
        }
    }
    public void Zapisano (View view)
    {
        Zapisany=wynik;
        Toast.makeText(this, "Wynik zapisano", Toast.LENGTH_LONG).show();

    }
    public void Wczytano (View view)
    {

        EditText editText = findViewById(R.id.pole);
        String input = editText.getText().toString();
        Toast.makeText(this, "Wynik wczytano", Toast.LENGTH_LONG).show();
        editText.setText(String.valueOf(Zapisany));
    }
    public void C(View view)
    {

        EditText editText = findViewById(R.id.pole);
        Toast.makeText(this, "Wyczyszczono", Toast.LENGTH_LONG).show();
        editText.setText("0");
    }
    public void wprowadzanie(View view)
    {
        EditText editText = findViewById(R.id.pole);
        String znak = ((Button) view).getText().toString();
        editText.append(znak);

    }

}