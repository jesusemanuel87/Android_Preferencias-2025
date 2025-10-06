package com.example.android_preferencias_2025;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.example.android_preferencias_2025.databinding.ActivityMostrarBinding;

public class MostrarActivity extends AppCompatActivity {

    private MostrarActivityViewModel mv;
    private ActivityMostrarBinding binding;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mv = ViewModelProvider.AndroidViewModelFactory.getInstance(getApplication()).create(MostrarActivityViewModel.class);
        binding = ActivityMostrarBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());


        mv.getMFuente().observe(this, new Observer<String>() {
            @Override
            public void onChanged(String fuente) {
                binding.tvFuente.setText(fuente);
            }
        });

        mv.getMTamaño().observe(this, new Observer<Integer>() {
            @Override
            public void onChanged(Integer integer) {
                binding.tvTamaO.setText(integer+"");
            }
        });

        mv.leerPreferencias();
    }
}