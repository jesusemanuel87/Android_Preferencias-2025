package com.example.android_preferencias_2025;

import android.app.Application;
import android.content.SharedPreferences;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;

public class MainActivityViewModel extends AndroidViewModel {


    public MainActivityViewModel(@NonNull Application application) {
        super(application);
    }

    public void guardarPreferencias(String fuente, String tamaño) {

        try{
        int tam = Integer.parseInt(tamaño);
        //para leer o guardar en un Archivo de Preferencias de nombre datos.xml uso getSharedPreferences:
            SharedPreferences sp = getApplication().getSharedPreferences("datos.xml", 0);
            SharedPreferences.Editor editor = sp.edit();
            editor.putString("fuente", fuente);
            editor.putInt("tamaño", tam);
            editor.commit();
            Toast.makeText(getApplication(), "Preferencias guardadas", Toast.LENGTH_SHORT).show();

    }catch (NumberFormatException nf){
            Toast.makeText(getApplication(), "Debe ser un número", Toast.LENGTH_SHORT).show();
        }
    }

    public void leerPreferencias() {

    }
}
