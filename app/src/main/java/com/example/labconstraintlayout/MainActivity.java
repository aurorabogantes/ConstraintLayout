package com.example.labconstraintlayout;

// Importaciones necesarias para el funcionamiento de la Activity
import android.os.Bundle;          // Para manejar el estado de la actividad
import android.view.View;           // Clase base para todos los componentes de UI
import android.widget.Button;       // Widget de botón
import android.widget.EditText;     // Widget de campo de texto editable
import android.widget.TextView;     // Widget de texto no editable
import android.widget.Toast;        // Para mostrar mensajes emergentes breves

import androidx.appcompat.app.AppCompatActivity; // Clase base para actividades con ActionBar

/**
 * MainActivity - Actividad principal de la aplicación.
 *
 * Esta clase demuestra el uso de ConstraintLayout mediante un formulario de registro
 * que utiliza las siguientes características:
 *
 * 1. POSICIONAMIENTO RELATIVO: Los elementos se ubican mediante constraints respecto
 *    a otros elementos o al contenedor padre.
 * 2. GUIDELINES: Líneas guía invisibles para alinear elementos con precisión.
 * 3. CHAINS (Cadenas): Agrupación de elementos distribuidos uniformemente.
 * 4. BIAS: Control proporcional de la posición entre dos constraints.
 *
 * Lenguaje: Java
 * Layout utilizado: ConstraintLayout (res/layout/activity_main.xml)
 */
public class MainActivity extends AppCompatActivity {

    // =====================================================================
    // DECLARACIÓN DE VARIABLES DE LOS COMPONENTES DE LA INTERFAZ
    // =====================================================================

    // Campos de texto editables donde el usuario ingresa datos
    private EditText etNombre;    // Campo para ingresar el nombre del usuario
    private EditText etEmail;     // Campo para ingresar el email del usuario
    private EditText etEdad;      // Campo para ingresar la edad del usuario

    // Botones de acción del formulario
    private Button btnRegistrar;  // Botón para procesar el registro
    private Button btnLimpiar;    // Botón para limpiar todos los campos

    // Texto para mostrar el resultado del registro
    private TextView tvResultado; // Muestra los datos registrados al usuario

    /**
     * Método onCreate: Se ejecuta cuando la actividad se crea por primera vez.
     * Aquí se inicializa la interfaz de usuario y se configuran los listeners.
     *
     * @param savedInstanceState Estado guardado previamente (null si es la primera vez).
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Llamada al método padre para completar la creación de la actividad
        super.onCreate(savedInstanceState);

        // setContentView: Establece el archivo XML que define la interfaz gráfica.
        // R.layout.activity_main hace referencia al archivo res/layout/activity_main.xml
        // que contiene nuestro ConstraintLayout con todos los elementos.
        setContentView(R.layout.activity_main);

        // =====================================================================
        // INICIALIZACIÓN DE COMPONENTES (findViewById)
        // =====================================================================
        // findViewById: Busca un componente en el layout XML por su ID y lo
        // vincula a la variable Java para poder manipularlo desde el código.

        etNombre    = findViewById(R.id.etNombre);      // Vincula el EditText de nombre
        etEmail     = findViewById(R.id.etEmail);        // Vincula el EditText de email
        etEdad      = findViewById(R.id.etEdad);         // Vincula el EditText de edad
        btnRegistrar = findViewById(R.id.btnRegistrar);  // Vincula el botón Registrar
        btnLimpiar  = findViewById(R.id.btnLimpiar);     // Vincula el botón Limpiar
        tvResultado = findViewById(R.id.tvResultado);    // Vincula el TextView de resultado

        // =====================================================================
        // CONFIGURACIÓN DEL BOTÓN "REGISTRAR"
        // =====================================================================
        // setOnClickListener: Establece un escuchador de eventos de clic.
        // Cuando el usuario presiona el botón, se ejecuta el código dentro de onClick.
        btnRegistrar.setOnClickListener(new View.OnClickListener() {
            /**
             * Método onClick: Se ejecuta cada vez que el usuario presiona el botón.
             * Valida los datos ingresados y muestra el resultado del registro.
             *
             * @param v La vista (botón) que fue presionada.
             */
            @Override
            public void onClick(View v) {
                // Obtener el texto de cada campo usando getText() y convertirlo
                // a String con toString(). trim() elimina espacios en blanco
                // al inicio y al final del texto.
                String nombre = etNombre.getText().toString().trim();
                String email  = etEmail.getText().toString().trim();
                String edad   = etEdad.getText().toString().trim();

                // =========================================================
                // VALIDACIÓN DE CAMPOS VACÍOS
                // =========================================================
                // isEmpty() verifica si el String está vacío (longitud 0).
                // Si algún campo está vacío, se muestra un mensaje de error.
                if (nombre.isEmpty() || email.isEmpty() || edad.isEmpty()) {
                    // Toast: Muestra un mensaje emergente breve en la pantalla.
                    // LENGTH_SHORT: El mensaje se muestra por un tiempo corto (~2 seg).
                    Toast.makeText(
                            MainActivity.this,           // Contexto de la actividad
                            "Por favor, complete todos los campos", // Mensaje
                            Toast.LENGTH_SHORT           // Duración del mensaje
                    ).show(); // show() es necesario para que el Toast se muestre

                    // return: Sale del método onClick sin ejecutar el resto del código
                    return;
                }

                // =========================================================
                // VALIDACIÓN DEL FORMATO DE EMAIL
                // =========================================================
                // contains("@"): Verifica que el email contenga el símbolo @.
                // Esta es una validación básica del formato de email.
                if (!email.contains("@")) {
                    Toast.makeText(
                            MainActivity.this,
                            "Por favor, ingrese un email válido",
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }

                // =========================================================
                // MOSTRAR RESULTADO DEL REGISTRO
                // =========================================================
                // Si todas las validaciones pasan, se construye el mensaje
                // de resultado y se muestra en el TextView.

                // Se construye un String con los datos del usuario usando
                // concatenación de cadenas y el carácter de nueva línea (\n).
                String resultado = "✅ Registro exitoso:\n\n"
                        + "👤 Nombre: " + nombre + "\n"
                        + "📧 Email: " + email + "\n"
                        + "🎂 Edad: " + edad + " años";

                // setText: Establece el texto que se muestra en el TextView
                tvResultado.setText(resultado);

                // setVisibility: Controla si el elemento es visible en pantalla.
                // View.VISIBLE = el elemento es visible y ocupa espacio.
                // View.GONE = el elemento es invisible y NO ocupa espacio.
                // View.INVISIBLE = el elemento es invisible pero SÍ ocupa espacio.
                tvResultado.setVisibility(View.VISIBLE);

                // Muestra un Toast confirmando el registro exitoso
                Toast.makeText(
                        MainActivity.this,
                        "¡Registro completado con éxito!",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });

        // =====================================================================
        // CONFIGURACIÓN DEL BOTÓN "LIMPIAR"
        // =====================================================================
        // Este botón restablece el formulario a su estado inicial.
        // Se usa una expresión lambda (forma simplificada del OnClickListener)
        // disponible en Java 8+.
        btnLimpiar.setOnClickListener(new View.OnClickListener() {
            /**
             * Limpia todos los campos del formulario y oculta el resultado.
             *
             * @param v La vista (botón) que fue presionada.
             */
            @Override
            public void onClick(View v) {
                // setText("") establece el texto a vacío, limpiando cada campo
                etNombre.setText("");
                etEmail.setText("");
                etEdad.setText("");

                // Ocultar el TextView de resultado usando View.GONE
                // (desaparece y no ocupa espacio en el layout)
                tvResultado.setVisibility(View.GONE);

                // requestFocus(): Coloca el cursor en el campo de nombre
                // para que el usuario pueda empezar a escribir inmediatamente
                etNombre.requestFocus();

                // Mensaje de confirmación al usuario
                Toast.makeText(
                        MainActivity.this,
                        "Formulario limpiado",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}