package com.example.mi_aplicacion;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class WelcomeActivity extends AppCompatActivity {

    TextView Forgot;
    Button btnBack;
    TextView Register;
    EditText Correo;
    EditText Pass;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        btnBack=findViewById(R.id.btnBack);
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        Register=findViewById(R.id.tvRegister);
        Register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent registrar=new Intent(WelcomeActivity.this, RegisterActivity.class);
                startActivity(registrar);
            }
        });

        Correo = findViewById(R.id.edtEmail1);
        Pass = findViewById(R.id.edtPassword1);
        Bundle Received = getIntent().getExtras();
        if (Received != null){
            String mensaje = Received.getString("correo");
            String contrasena = Received.getString("clave");
            Correo.setText(mensaje);
            Pass.setText(contrasena);
        }

        Forgot=findViewById(R.id.tvForgot);
        Forgot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String correo = Correo.getText().toString();
                Bundle bonito = new Bundle();
                bonito.putString("edtcorreo", correo);
                Intent ir=new Intent(WelcomeActivity.this, VerificationActivity.class);
                ir.putExtras(bonito);
                startActivity(ir);
            }
        });
    }
}