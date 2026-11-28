import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.gestiondeservicios.R
import com.example.gestiondeservicios.tarjeta
import servicio.registroServicio
import kotlin.jvm.java

class Adaptador(private val registrodatos: List<datos>):
    RecyclerView.Adapter<Adaptador.ViewHolderClass>()
{
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): Adaptador.ViewHolderClass
    {
        val view = LayoutInflater.from(parent.context).
        inflate(R.layout.activity_itemholder,parent,false);
        return ViewHolderClass(view);
    }

    override fun onBindViewHolder(
        holder: Adaptador.ViewHolderClass,
        position: Int
    )
    {
        val item = registroServicio[position]
        val context = holder.itemView.context
        holder.nombreAdap.text=item.nombreDatos;
        holder.fechaAdap.text=item.fechaDatos;
        holder.prioAdap.text=item.prioridadDatos;
        holder.nombreAdap.setOnClickListener {
            val tarjeta = Intent(context, tarjeta::class.java)
            tarjeta.putExtra("pos", position)
            context.startActivity(tarjeta);
        }
    }

    override fun getItemCount(): Int = registrodatos.size;

    class ViewHolderClass(view: View): RecyclerView.ViewHolder(view)
    {
        val nombreAdap = view.findViewById<TextView>(R.id.itemNomb)
        val fechaAdap = view.findViewById<TextView>(R.id.itemFecha)
        val prioAdap = view.findViewById<TextView>(R.id.itemPrio)
    }
}