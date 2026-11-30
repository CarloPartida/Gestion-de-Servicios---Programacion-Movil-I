import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.gestiondeservicios.R

//Clase que vincula la lista con el recyclerview
class eliminaradapter(private val listaServicios: List<datos>) :
    RecyclerView.Adapter<eliminaradapter.ViewHolderClass>() {

    class ViewHolderClass(view: View) :
        RecyclerView.ViewHolder(view) {
        val chk = view.findViewById<CheckBox>(R.id.chkeliminar)
        val nombre = view.findViewById<TextView>(R.id.itemnombreeli)
        val fecha = view.findViewById<TextView>(R.id.itemfechaeli)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolderClass {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.itemeliminar, parent, false)
        return ViewHolderClass(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolderClass,
        position: Int
    ) {
        //Recupera el objeto de los datos desde la lista
        val item = listaServicios[position]

        //Define los siguientes datos:
        holder.nombre.text = item.nombreDatos
        holder.fecha.text = item.fechaDatos
        holder.chk.isChecked = servicio.seleccionados.contains(item)

        holder.chk.setOnClickListener {
            if (holder.chk.isChecked)
            {
                servicio.seleccionados.add(item)
            }
            else
            {
                servicio.seleccionados.remove(item)
            }
        }
    }
    //Cantidad de elementos para renderizar las filas
    override fun getItemCount(): Int = listaServicios.size
}