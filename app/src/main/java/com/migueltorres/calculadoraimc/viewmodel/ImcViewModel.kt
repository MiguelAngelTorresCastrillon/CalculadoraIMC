package com.migueltorres.calculadoraimc.viewmodel


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.migueltorres.calculadoraimc.model.ImcResult


class ImcViewModel : ViewModel() {
    var peso by mutableStateOf("")
        private set
    var altura by mutableStateOf("")
        private set
    var resultado by mutableStateOf(ImcResult())
        private set
    var mensajeError by mutableStateOf("")
        private set
    fun onPesoChange(nuevoPeso: String) {
        peso = nuevoPeso
        mensajeError = ""
    }

    fun onAlturaChange(nuevaAltura: String) {
        altura = nuevaAltura
        mensajeError = ""
    }


    fun calcularImc() {

        if (peso.isBlank() || altura.isBlank()) {
            mensajeError = "Por favor, complete todos los campos"
            resultado = ImcResult()
            return
        }

        val pesoKg = peso.toDoubleOrNull()
        val alturaCm = altura.toDoubleOrNull()

        if (pesoKg == null || alturaCm == null) {
            mensajeError = "Por favor, ingrese valores numéricos válidos"
            resultado = ImcResult()
            return
        }

        if (pesoKg <= 0 || pesoKg > 500) {
            mensajeError = "El peso debe estar entre 1 y 500 kg"
            resultado = ImcResult()
            return
        }

        if (alturaCm <= 0 || alturaCm > 300) {
            mensajeError = "La altura debe estar entre 1 y 300 cm"
            resultado = ImcResult()
            return
        }


        val alturaMetros = alturaCm / 100.0
        val imcCalculado = pesoKg / (alturaMetros * alturaMetros)
        val (clasificacion, color) = obtenerClasificacion(imcCalculado)

        resultado = ImcResult(
            imc = imcCalculado,
            clasificacion = clasificacion,
            color = color
        )

        mensajeError = ""
    }
    private fun obtenerClasificacion(imc: Double): Pair<String, Long> {
        return when {
            imc < 18.5 -> Pair("Bajo peso", 0xFFBBDEFB)
            imc < 25.0 -> Pair("Peso normal", 0xFFC8E6C9)
            imc < 30.0 -> Pair("Sobrepeso", 0xFFFFF9C4)
            else -> Pair("Obesidad", 0xFFFFCDD2)
        }
    }

    fun limpiarCampos() {
        peso = ""
        altura = ""
        resultado = ImcResult()
        mensajeError = ""
    }
}