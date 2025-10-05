package com.example.prodocuinvent;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.List;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

public class MainPanelActivity extends AppCompatActivity {

    @Override
    protected void onStart() {
        super.onStart();

        // 1) Si no hay sesión, vuelve al login
        if (FirebaseAuth.getInstance().getCurrentUser() == null) {
            startActivity(new Intent(this, MainActivity.class));
            finish();
            return;
        }

        // 2) Lee el nombre desde Firestore y actualiza el TextView
        String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
        FirebaseFirestore.getInstance()
                .collection("users").document(uid)
                .get()
                .addOnSuccessListener(doc -> {
                    if (doc.exists()) {
                        String nombre = doc.getString("nombre");
                        if (nombre == null || nombre.isEmpty()) nombre = "Usuario";
                        TextView tvWelcome = findViewById(R.id.tvWelcome);
                        if (tvWelcome != null) tvWelcome.setText("Bienvenido, " + nombre + " 👋");
                    }
                });
    }

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_panel);



        TabLayout tabs = findViewById(R.id.tabMain);
        if (tabs != null && tabs.getTabCount() == 0) {
            tabs.addTab(tabs.newTab().setText(getString(R.string.nav_home)));
            tabs.addTab(tabs.newTab().setText(getString(R.string.nav_services)));
            tabs.addTab(tabs.newTab().setText(getString(R.string.nav_prices)));
            tabs.addTab(tabs.newTab().setText(getString(R.string.nav_blog)));
            tabs.addTab(tabs.newTab().setText(getString(R.string.nav_contact)));
        }


        // --- Carrusel horizontal ---
        RecyclerView rv = findViewById(R.id.rvBenefits);
        rv.setLayoutManager(new LinearLayoutManager(this, RecyclerView.HORIZONTAL, false));
        rv.setHasFixedSize(true);
        // Snap por tarjeta (efecto carrusel)
        SnapHelper snap = new PagerSnapHelper();
        snap.attachToRecyclerView(rv);
        // Espaciado entre tarjetas
        rv.addItemDecoration(new SpaceItemDecoration(12));

        List<Benefit> data = new ArrayList<>();
        data.add(new Benefit(R.drawable.inventario, "Control de inventario",
                "Administra productos, entradas y salidas en tiempo real."));
        data.add(new Benefit(R.drawable.cloud, "Acceso desde cualquier lugar",
                "Disponible 24/7 en la nube, sin instalaciones complicadas."));
        data.add(new Benefit(R.drawable.seguridad, "Seguridad",
                "Datos protegidos con encriptación y backups."));
        data.add(new Benefit(R.drawable.empresas, "Instituciones y empresas",
                "Pensado para colegios, universidades y empresas."));

        rv.setAdapter(new BenefitAdapter(data));

        // --- Menú de usuario: Cerrar sesión ---
        ImageButton btnUser = findViewById(R.id.btnUser);
        btnUser.setOnClickListener(v -> {
            PopupMenu pm = new PopupMenu(this, v);
            pm.getMenu().add(0, 1, 0, getString(R.string.cerrar_sesion));
            pm.setOnMenuItemClickListener(item -> {
                if (item.getItemId() == 1) {
                    FirebaseAuth.getInstance().signOut(); // <-- importante
                    startActivity(new Intent(MainPanelActivity.this, MainActivity.class));
                    finish();
                    return true;
                }
                return false;
            });
            pm.show();
        });

        // Ayuda
        ImageButton btnHelp = findViewById(R.id.btnHelp);
        btnHelp.setOnClickListener(v ->
                Toast.makeText(this, "Ayuda (próximamente)", Toast.LENGTH_SHORT).show());
    }
}



