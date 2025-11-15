package com.example.panaderia

import android.app.Application
import com.google.firebase.FirebaseApp

class PanaderiaApp : Application() {
    override fun onCreate() {
        super.onCreate()
        // Inicializa Firebase. Asegúrate de tener google-services.json en el módulo app.
        FirebaseApp.initializeApp(this)
    }
}

