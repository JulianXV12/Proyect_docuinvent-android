package com.example.prodocuinvent;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class RegisterActivity extends AppCompatActivity {

    private TextInputEditText etNombre, etEmail, etCelular, etPass, etPass2;
    private MaterialButton btnRegister;
    private final FirebaseAuth auth = FirebaseAuth.getInstance();
    private final FirebaseFirestore db = FirebaseFirestore.getInstance();

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registrer); // layout de registro

        etNombre = findViewById(R.id.etNombre);
        etEmail  = findViewById(R.id.etEmail);
        etCelular= findViewById(R.id.etCelular);
        etPass   = findViewById(R.id.etPass);
        etPass2  = findViewById(R.id.etPass2);
        btnRegister = findViewById(R.id.btnRegistrar);

        btnRegister.setOnClickListener(v -> doRegister());
    }

    private void doRegister() {
        String nombre = val(etNombre);
        String email  = val(etEmail);
        String cel    = val(etCelular);
        String pass   = val(etPass);
        String pass2  = val(etPass2);

        if (TextUtils.isEmpty(nombre)) { etNombre.setError("Nombre requerido"); return; }
        if (TextUtils.isEmpty(email))  { etEmail.setError("Correo requerido"); return; }
        if (TextUtils.isEmpty(pass))   { etPass.setError("Contraseña requerida"); return; }
        if (!pass.equals(pass2))       { etPass2.setError("Las contraseñas no coinciden"); return; }
        if (pass.length() < 6)         { etPass.setError("Mínimo 6 caracteres"); return; }

        btnRegister.setEnabled(false);

        auth.createUserWithEmailAndPassword(email, pass)
                .addOnSuccessListener(res -> {
                    String uid = res.getUser().getUid();
                    Map<String, Object> user = new HashMap<>();
                    user.put("nombre", nombre);
                    user.put("email", email);
                    user.put("celular", cel);
                    user.put("createdAt", System.currentTimeMillis());

                    db.collection("users").document(uid)
                            .set(user)
                            .addOnSuccessListener(v -> {
                                Toast.makeText(this, "Cuenta creada", Toast.LENGTH_SHORT).show();
                                goPanelAndFinish();
                            })
                            .addOnFailureListener(e -> {
                                btnRegister.setEnabled(true);
                                Toast.makeText(this, "Guardando perfil: " + e.getMessage(), Toast.LENGTH_LONG).show();
                            });
                })
                .addOnFailureListener(e -> {
                    btnRegister.setEnabled(true);
                    Toast.makeText(this, "Registro: " + e.getMessage(), Toast.LENGTH_LONG).show();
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
