package com.example.panaderia.utils

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager

/**
 * Helper para manejar vibraciones en la aplicación
 * Proporciona feedback táctil para mejorar la experiencia del usuario
 */
object VibrationHelper {

    /**
     * Vibración corta para clicks de botones
     * Duración: 50ms
     */
    fun vibrarClick(context: Context) {
        vibrar(context, 50)
    }

    /**
     * Vibración de éxito (patrón doble)
     * Patrón: corto-pausa-corto
     */
    fun vibrarExito(context: Context) {
        vibrar(context, longArrayOf(0, 100, 50, 100))
    }

    /**
     * Vibración de error (patrón triple)
     * Patrón: corto-pausa-corto-pausa-corto
     */
    fun vibrarError(context: Context) {
        vibrar(context, longArrayOf(0, 200, 100, 200, 100, 200))
    }

    /**
     * Vibración de confirmación
     * Duración: 100ms
     */
    fun vibrarConfirmacion(context: Context) {
        vibrar(context, 100)
    }

    /**
     * Vibrar con una duración específica
     */
    private fun vibrar(context: Context, duracion: Long) {
        val vibrator = getVibrator(context) ?: return

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator.vibrate(
                VibrationEffect.createOneShot(duracion, VibrationEffect.DEFAULT_AMPLITUDE)
            )
        } else {
            @Suppress("DEPRECATION")
            vibrator.vibrate(duracion)
        }
    }

    /**
     * Vibrar con un patrón específico
     * @param patron Array de tiempos [espera, vibración, espera, vibración, ...]
     */
    private fun vibrar(context: Context, patron: LongArray) {
        val vibrator = getVibrator(context) ?: return

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator.vibrate(
                VibrationEffect.createWaveform(patron, -1)
            )
        } else {
            @Suppress("DEPRECATION")
            vibrator.vibrate(patron, -1)
        }
    }

    /**
     * Obtener el servicio de vibración según la versión de Android
     */
    private fun getVibrator(context: Context): Vibrator? {
        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val vibratorManager = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
                vibratorManager?.defaultVibrator
            } else {
                @Suppress("DEPRECATION")
                context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}

