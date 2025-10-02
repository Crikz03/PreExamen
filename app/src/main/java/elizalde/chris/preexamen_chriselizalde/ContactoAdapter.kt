package elizalde.chris.preexamen_chriselizalde

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import elizalde.chris.preexamen_chriselizalde.databinding.ContactoBinding

class ContactoAdapter(
    private val contactos: List<Contacto>,
    private val onClick: (Contacto) -> Unit
) : RecyclerView.Adapter<ContactoAdapter.ContactoViewHolder>() {

    inner class ContactoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvNombre: TextView = itemView.findViewById(R.id.tvNombre)
        private val tvNumero: TextView = itemView.findViewById(R.id.tvNumero)

        fun bind(contacto: Contacto) {
            tvNombre.text = "${contacto.nombre} ${contacto.apellido}"
            tvNumero.text = contacto.numero

            itemView.setOnClickListener {
                onClick(contacto)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.contacto, parent, false)
        return ContactoViewHolder(view)
    }

    override fun onBindViewHolder(holder: ContactoViewHolder, position: Int) {
        holder.bind(contactos[position])
    }

    override fun getItemCount(): Int = contactos.size
}
