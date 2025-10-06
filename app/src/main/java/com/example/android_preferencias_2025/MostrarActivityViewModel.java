package com.example.android_preferencias_2025;

import android.app.Application;
import android.content.SharedPreferences;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

public class MostrarActivityViewModel extends AndroidViewModel {

    // Ahora, a diferencia de como lo veniamos haciendo, inicializamos los mutables aca usando get
    private MutableLiveData<String> mFuente = new MutableLiveData<>();
    private MutableLiveData<Integer> mTamaño = new MutableLiveData<>();

    public MostrarActivityViewModel(@NonNull Application application) {
        super(application);
    }
    public LiveData<String> getMFuente() {
        return mFuente;
    }
    public LiveData<Integer> getMTamaño() {
        return mTamaño;
    }
    public void leerPreferencias() {
        SharedPreferences sp = getApplication().getSharedPreferences("datos.xml", 0);
        String fuente = sp.getString("fuente", "Arial");
        int tamaño = sp.getInt("tamaño", 14);
        mFuente.setValue(fuente);
        mTamaño.setValue(tamaño);
    }
}
