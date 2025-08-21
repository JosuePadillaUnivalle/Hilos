package com.example.threadexample;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Referencias
    private TextView TextViewTitulo;
    private Button ButtonEnviar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Referencias del XML
        TextViewTitulo = findViewById(R.id.TextViewTitulo);
        ButtonEnviar   = findViewById(R.id.ButtonEnviar);

        // Listener dentro de onCreate
        ButtonEnviar.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                TextViewTitulo.setText("¡Hilo ejecutado exitosamente!");
            }
        });
    }
}
