package pe.edu.upn.myksqlitecontactos

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class MyAdaptador(private val context: Context):BaseAdapter() {
    private lateinit var lblmynombre:TextView
    private lateinit var lblmyalias:TextView
    private lateinit var lblmyedad:TextView
    private lateinit var myImg:ImageView

    override fun getCount(): Int {
        return MyGlobal.miscontactos.size
    }
    override fun getItem(position: Int): Any {
        return position.toLong()
    }
    override fun getItemId(p0: Int): Long {
        return p0.toLong()
    }
    override fun getView(position: Int,  convertView: View?, parent: ViewGroup?): View {
        var convertView = convertView
        convertView = LayoutInflater.from(context).inflate(R.layout.misfilas,parent,false)
        lblmynombre = convertView.findViewById(R.id.lblmynombre)
        lblmyalias = convertView.findViewById(R.id.lblmyalias)
        lblmyedad = convertView.findViewById(R.id.lblmyedad)
        myImg = convertView.findViewById(R.id.myImg)
        lblmynombre.setText(MyGlobal.miscontactos[position].nombre)
        lblmyalias.setText(MyGlobal.miscontactos[position].alias)
        lblmyedad.setText(MyGlobal.miscontactos[position].edad.toString())
        return convertView
    }
}