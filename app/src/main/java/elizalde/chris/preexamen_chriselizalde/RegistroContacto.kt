package elizalde.chris.preexamen_chriselizalde

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import elizalde.chris.preexamen_chriselizalde.databinding.RegistroContactoBinding

/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
class RegistroContacto : Fragment() {

    private lateinit var etNombre: EditText
    private lateinit var etApellido: EditText
    private lateinit var etFechaNacimiento: EditText
    private lateinit var etNumero: EditText
    private lateinit var btnGuardar: Button

    companion object {
        fun newInstance() = RegistroContacto()
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.registro_contacto, container, false)

        etNombre = view.findViewById(R.id.etNombre)
        etApellido = view.findViewById(R.id.etApellido)
        etFechaNacimiento = view.findViewById(R.id.etFechaNacimiento)
        etNumero = view.findViewById(R.id.etNumero)
        btnGuardar = view.findViewById(R.id.btnGuardar)

        btnGuardar.setOnClickListener {
            guardarContacto()
        }

        return view
    }

    private fun guardarContacto() {
        val nombre = etNombre.text.toString().trim()
        val apellido = etApellido.text.toString().trim()
        val fecha = etFechaNacimiento.text.toString().trim()
        val numero = etNumero.text.toString().trim()

        if (nombre.isEmpty() || apellido.isEmpty() || fecha.isEmpty() || numero.isEmpty()) {
            Toast.makeText(requireContext(), "Por favor completa todos los campos", Toast.LENGTH_SHORT).show()
            return
        }

        val contacto = Contacto(nombre, apellido, fecha, numero)

        (requireActivity() as MainActivity).agregarContacto(contacto)

        Toast.makeText(requireContext(), "Contacto guardado", Toast.LENGTH_SHORT).show()

        requireActivity().onBackPressed()
    }
}