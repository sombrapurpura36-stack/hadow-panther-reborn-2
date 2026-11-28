package com.shadowpanther.game;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    LinearLayout menu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mostrarMenu();
    }

    void mostrarMenu() {
        menu = new LinearLayout(this);
        menu.setOrientation(LinearLayout.VERTICAL);
        menu.setGravity(Gravity.CENTER);
        menu.setPadding(30,30,30,30);
        menu.setBackgroundColor(Color.rgb(5,10,15));

        TextView titulo = new TextView(this);
        titulo.setText("SHADOW PANTHER");
        titulo.setTextSize(36);
        titulo.setTextColor(Color.GREEN);
        titulo.setGravity(Gravity.CENTER);
        menu.addView(titulo);

        Button jugar = new Button(this);
        jugar.setText("NUEVA PARTIDA");
        menu.addView(jugar);

        Button opciones = new Button(this);
        opciones.setText("OPCIONES");
        menu.addView(opciones);

        jugar.setOnClickListener(v -> seleccionarPersonaje());
        opciones.setOnClickListener(v -> mostrarOpciones());

        setContentView(menu);
    }

    void seleccionarPersonaje() {
        menu.removeAllViews();

        TextView titulo = new TextView(this);
        titulo.setText("ELIGE TU PERSONAJE");
        titulo.setTextColor(Color.GREEN);
        titulo.setTextSize(28);
        menu.addView(titulo);

        Button hombre = new Button(this);
        hombre.setText("SOLDADO");
        menu.addView(hombre);

        Button mujer = new Button(this);
        mujer.setText("SOLDADO FEMENINA");
        menu.addView(mujer);

        hombre.setOnClickListener(v -> iniciarJuego("SOLDADO"));
        mujer.setOnClickListener(v -> iniciarJuego("SOLDADO FEMENINA"));
    }

    void iniciarJuego(String personaje) {
        TextView pantalla = new TextView(this);
        pantalla.setText("SHADOW PANTHER\n\n" + personaje +
                "\n\nMISION 01\n\nPREPARATE PARA LA MISION");
        pantalla.setTextColor(Color.GREEN);
        pantalla.setTextSize(25);
        pantalla.setGravity(Gravity.CENTER);
        pantalla.setBackgroundColor(Color.BLACK);
        setContentView(pantalla);
    }

    void mostrarOpciones() {
        TextView pantalla = new TextView(this);
        pantalla.setText("OPCIONES\n\nSHADOW PANTHER\nSonido activado");
        pantalla.setTextColor(Color.GREEN);
        pantalla.setTextSize(25);
        pantalla.setGravity(Gravity.CENTER);
        pantalla.setBackgroundColor(Color.BLACK);
        setContentView(pantalla);
    }
}
