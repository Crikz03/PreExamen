package elizalde.chris.preexamen_chriselizalde

import android.os.Bundle
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.activity.addCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private val contactos = mutableListOf<Contacto>()
    private lateinit var adapter: ContactoAdapter
    private lateinit var recyclerView: RecyclerView
    private lateinit var fragmentContainer: View
    private lateinit var emptyStateLayout: View

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        fragmentContainer = findViewById(R.id.fragment_container)
        emptyStateLayout = findViewById(R.id.emptyStateLayout)

        actualizarVistaVacia()

        adapter = ContactoAdapter(contactos) { contacto ->
            mostrarDetalleContacto(contacto)
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        val fab: FloatingActionButton = findViewById(R.id.fabAgregar)
        fab.setOnClickListener {
            mostrarFormularioRegistro()
        }

        onBackPressedDispatcher.addCallback(this) {
            if (supportFragmentManager.backStackEntryCount > 0) {
                recyclerView.visibility = View.VISIBLE
                fragmentContainer.visibility = View.GONE
                actualizarVistaVacia()
                supportFragmentManager.popBackStack()
            } else {
                isEnabled = false
                onBackPressedDispatcher.onBackPressed()
            }
        }
    }

    private fun mostrarFormularioRegistro() {
        recyclerView.visibility = View.GONE
        fragmentContainer.visibility = View.VISIBLE

        val fragment = RegistroContacto.newInstance()
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }

    private fun mostrarDetalleContacto(contacto: Contacto) {
        recyclerView.visibility = View.GONE
        fragmentContainer.visibility = View.VISIBLE

        val fragment = DetalleContacto.newInstance(contacto)
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }

    fun agregarContacto(contacto: Contacto) {
        contactos.add(contacto)
        adapter.notifyItemInserted(contactos.size - 1)
        actualizarVistaVacia()
    }

    private fun actualizarVistaVacia() {
        if (contactos.isEmpty()) {
            emptyStateLayout.visibility = View.VISIBLE
            recyclerView.visibility = View.GONE
        } else {
            emptyStateLayout.visibility = View.GONE
            recyclerView.visibility = View.VISIBLE
        }
    }
}