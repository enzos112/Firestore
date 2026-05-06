package com.example.actividadsemana7

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.actividadsemana7.ui.theme.ActividadSemana7Theme
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : ComponentActivity() {

    // 1. Instancia de la base de datos (Firestore)
    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        // --- PRUEBAS DEL CRUD (Míralas en el Logcat abajo) ---
        guardarPersona() // C: Crear
        leerDatos()      // R: Leer
        // ---------------------------------------------------

        setContent {
            ActividadSemana7Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Firebase Firestore CRUD",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }

    // C: CREATE - Guardar un nuevo registro
    private fun guardarPersona() {
        val persona = Persona(nombre = "Carlos", edad = 22)
        db.collection("personas")
            .add(persona)
            .addOnSuccessListener { doc -> 
                println("Guardado con ID: ${doc.id}")
            }
            .addOnFailureListener { e -> 
                println("Error al guardar: ${e.message}")
            }
    }

    // R: READ - Leer todos los registros existentes
    private fun leerDatos() {
        db.collection("personas")
            .get()
            .addOnSuccessListener { resultado ->
                for (documento in resultado) {
                    println("📄 Documento: ${documento.id} => ${documento.data}")
                }
            }
    }

    // U: UPDATE - Actualizar datos (necesitas el ID del documento)
    private fun actualizarPersona(idDocumento: String) {
        db.collection("personas").document(idDocumento)
            .update("edad", 30)
            .addOnSuccessListener { println("Actualizado con éxito") }
    }

    // D: DELETE - Eliminar un registro (necesitas el ID del documento)
    private fun eliminarPersona(idDocumento: String) {
        db.collection("personas").document(idDocumento)
            .delete()
            .addOnSuccessListener { println(" Eliminado con éxito") }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(text = "Proyecto: $name", modifier = modifier)
}
