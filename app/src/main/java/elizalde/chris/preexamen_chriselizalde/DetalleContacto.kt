package elizalde.chris.preexamen_chriselizalde

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import elizalde.chris.preexamen_chriselizalde.databinding.DetalleContactoBinding

/**
 * A simple [Fragment] subclass as the second destination in the navigation.
 */
class DetalleContacto : Fragment() {

    private lateinit var tvDetalle: TextView

    companion object {
        private const val ARG_NOMBRE = "nombre"
        private const val ARG_APELLIDO = "apellido"
        private const val ARG_FECHA = "fechaNacimiento"
        private const val ARG_NUMERO = "numero"

        fun newInstance(contacto: Contacto): DetalleContacto {
            val fragment = DetalleContacto()
            val args = Bundle().apply {
                putString(ARG_NOMBRE, contacto.nombre)
                putString(ARG_APELLIDO, contacto.apellido)
                putString(ARG_FECHA, contacto.fechaNacimiento)
                putString(ARG_NUMERO, contacto.numero)
            }
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.detalle_contacto, container, false)

        tvDetalle = view.findViewById(R.id.tvDetalle)

        val nombre = arguments?.getString(ARG_NOMBRE) ?: ""
        val apellido = arguments?.getString(ARG_APELLIDO) ?: ""
        val fecha = arguments?.getString(ARG_FECHA) ?: ""
        val numero = arguments?.getString(ARG_NUMERO) ?: ""

        tvDetalle.text = """
            Nombre: $nombre $apellido
            Fecha de Nacimiento: $fecha
            Número: $numero
        """.trimIndent()

        return view
    }
}