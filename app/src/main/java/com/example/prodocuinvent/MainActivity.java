package com.example.prodocuinvent;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText etEmail, etPass;
    private MaterialButton btnLogin;
    private TextView tvRegister;
    private View btn;
    private final FirebaseAuth auth = FirebaseAuth.getInstance();

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etEmail   = findViewById(R.id.etEmail);
        etPass    = findViewById(R.id.etPass);
        btnLogin  = findViewById(R.id.btnLogin);
        tvRegister= findViewById(R.id.tvRegister); // Text “Registrarse”

        btnLogin.setOnClickListener(v -> doLogin());
        if (tvRegister != null) {
            tvRegister.setOnClickListener(v ->
                    startActivity(new Intent(this, RegisterActivity.class)));
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
        // Si ya hay sesión, entra directo al panel
        if (auth.getCurrentUser() != null) {
            goPanelAndFinish();
        }
    }

    private void doLogin() {
        String email = val(etEmail), pass = val(etPass);

        if (TextUtils.isEmpty(email)) { etEmail.setError("Ingresa tu correo"); return; }
        if (TextUtils.isEmpty(pass))  { etPass.setError("Ingresa tu contraseña"); return; }

        btnLogin.setEnabled(false);
        auth.signInWithEmailAndPassword(email, pass)
                .addOnSuccessListener(r -> {
                    Toast.makeText(this, "¡Bienvenido!", Toast.LENGTH_SHORT).show();
                    goPanelAndFinish();
                })
                .addOnFailureListener(e -> {
                    btnLogin.setEnabled(true);
                    Toast.makeText(this, "Error de acceso: " + e.getMessage(), Toast.LENGTH_LONG).show();
                });
    }

    private void goPanelAndFinish() {
        Intent i = new Intent(this, MainPanelActivity.class);
        i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(i);
        finish();
    }

    private String val(TextInputEditText e) {
        return e.getText()==null ? "" : e.getText().toString().trim();
    }
}






