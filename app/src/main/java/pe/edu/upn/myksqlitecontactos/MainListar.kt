package pe.edu.upn.myksqlitecontactos

import android.content.Intent
import android.os.Bundle
import android.widget.AdapterView.OnItemLongClickListener
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import pe.edu.upn.myksqlitecontactos.databinding.ActivityMainListarBinding

class MainListar : AppCompatActivity() {
    lateinit var binding: ActivityMainListarBinding
    var adapter : MyAdaptador? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivityMainListarBinding.inflate(layoutInflater)
        setContentView(binding.root)
        adapter = MyAdaptador(applicationContext)
        var db = Conexion(this)
        MyGlobal.miscontactos = db.ListaContactos()

        binding.lvmiscontactos.adapter = adapter
        binding.lvmiscontactos.setOnItemClickListener{parent,view,position,id->
            var nombre:String = MyGlobal.miscontactos[position].nombre
            Toast.makeText(applicationContext,nombre,Toast.LENGTH_LONG).show()
        }
        binding.lvmiscontactos.adapter = adapter
        binding.lvmiscontactos.setOnItemClickListener { parent, view, position, id ->

            intent = Intent(applicationContext, MainActivity::class.java)
            val nombre:String=MyGlobal.miscontactos[position].nombre
            val alias:String=MyGlobal.miscontactos[position].alias
            val edad:Int=MyGlobal.miscontactos[position].edad
            val idcontacto:Int=MyGlobal.miscontactos[position].idcontacto
            with(intent){
                putExtra("idcontacto", idcontacto)
                putExtra("nombre", nombre)
                putExtra("alias", alias)
                putExtra("edad", edad)
                //putExtra("idcontacto", idcontacto)
            }
            startActivity(intent)
        }
        binding.lvmiscontactos.setOnItemLongClickListener(OnItemLongClickListener { parent, view, position, id ->
            val idcontacto:Int=MyGlobal.miscontactos[position].idcontacto
            val builder: AlertDialog.Builder = AlertDialog.Builder(this)
            builder
                .setMessage("Confirma Eliminar este Contacto ? ")
                .setTitle("Eliminar contacto")
                .setPositiveButton("Si") { dialog, which ->
                    db.EliminarContacto(idcontacto)
                    Toast.makeText(applicationContext,"Contacto eliminado",Toast.LENGTH_LONG).show()
                    MyGlobal.miscontactos = db.ListaContactos()
                    binding.lvmiscontactos.adapter = adapter
                }
                .setNegativeButton("No") { dialog, which ->
                    // Do something else.
                }
            val dialog: AlertDialog = builder.create()
            dialog.show()
            true
        })
        /*enableEdgeToEdge()
        setContentView(R.layout.activity_main_listar)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }*/
    }
}