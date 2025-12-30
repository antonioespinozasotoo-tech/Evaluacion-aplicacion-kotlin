package aespinozaeva1

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat
import cl.aespinozaeva1.R
import aespinozaeva1.modelo.ItemMenu
import aespinozaeva1.modelo.CuentaMesa
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    // Formato moneda chilena
    private val formatoCL = NumberFormat.getCurrencyInstance(
        Locale.Builder().setLanguage("es").setRegion("CL").build()
    )

    // Items del menú
    private val pastel = ItemMenu("Pastel de Choclo", "12000")
    private val cazuela = ItemMenu("Cazuela", "10000")

    // Cuenta de la mesa
    private val cuentaMesa = CuentaMesa()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Referencias a vistas
        val edtPastel = findViewById<EditText>(R.id.edtCantPastel)
        val edtCazuela = findViewById<EditText>(R.id.edtCantCazuela)

        val txtSubtotalPastel = findViewById<TextView>(R.id.txtSubtotalPastel)
        val txtSubtotalCazuela = findViewById<TextView>(R.id.txtSubtotalCazuela)

        val txtTotalComida = findViewById<TextView>(R.id.txtTotalComida)
        val txtPropina = findViewById<TextView>(R.id.txtPropina)
        val txtTotalFinal = findViewById<TextView>(R.id.txtTotalFinal)

        val switchPropina = findViewById<SwitchCompat>(R.id.switchPropina)

        // Eventos de texto
        edtPastel.addTextChangedListener(crearTextWatcher { actualizarCuenta(edtPastel, edtCazuela, txtSubtotalPastel, txtSubtotalCazuela, txtTotalComida, txtPropina, txtTotalFinal, switchPropina) })
        edtCazuela.addTextChangedListener(crearTextWatcher { actualizarCuenta(edtPastel, edtCazuela, txtSubtotalPastel, txtSubtotalCazuela, txtTotalComida, txtPropina, txtTotalFinal, switchPropina) })

        // Evento del switch
        switchPropina.setOnCheckedChangeListener { _, _ ->
            actualizarCuenta(edtPastel, edtCazuela, txtSubtotalPastel, txtSubtotalCazuela, txtTotalComida, txtPropina, txtTotalFinal, switchPropina)
        }

        // Inicializa la pantalla
        actualizarCuenta(edtPastel, edtCazuela, txtSubtotalPastel, txtSubtotalCazuela, txtTotalComida, txtPropina, txtTotalFinal, switchPropina)
    }

    private fun actualizarCuenta(
        edtPastel: EditText,
        edtCazuela: EditText,
        txtSubtotalPastel: TextView,
        txtSubtotalCazuela: TextView,
        txtTotalComida: TextView,
        txtPropina: TextView,
        txtTotalFinal: TextView,
        switchPropina: SwitchCompat
    ) {
        cuentaMesa.aceptaPropina = switchPropina.isChecked

        val cantPastel = edtPastel.text.toString().toIntOrNull() ?: 0
        val cantCazuela = edtCazuela.text.toString().toIntOrNull() ?: 0

        cuentaMesa.agregarItem(pastel, cantPastel)
        cuentaMesa.agregarItem(cazuela, cantCazuela)

        txtSubtotalPastel.text = getString(R.string.subtotal, formatoCL.format(pastel.precioInt() * cantPastel))
        txtSubtotalCazuela.text = getString(R.string.subtotal, formatoCL.format(cazuela.precioInt() * cantCazuela))

        txtTotalComida.text = formatoCL.format(cuentaMesa.calcularTotalSinPropina())
        txtPropina.text = formatoCL.format(cuentaMesa.calcularPropina())
        txtTotalFinal.text = getString(R.string.total, formatoCL.format(cuentaMesa.calcularTotalConPropina()))
    }

    // TextWatcher
    private fun crearTextWatcher(onChange: () -> Unit): TextWatcher {
        return object : TextWatcher {
            override fun afterTextChanged(s: Editable?) { onChange() }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        }
    }
}
