package pe.edu.upn.myksqlitecontactos

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import pe.edu.upn.myksqlitecontactos.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    var idcontacto:Int=0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        var db = Conexion(this)
        val bundle: Bundle? = intent.extras
        bundle?.let {
            bundle.apply {
                val nombre: String? = getString("nombre")
                val alias: String? = getString("alias")
                val edad: Int = getInt("edad",0)
                idcontacto = getInt("idcontacto")
                binding.txtnombre.setText(nombre)
                binding.txtalias.setText(alias)
                binding.txtedad.setText(edad.toString())
                binding.btnagregar.setText("Modificar")
            }
        }
        binding.btnagregar.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                var nombre:String = binding.txtnombre.getText().toString()
                var alias:String = binding.txtalias.getText().toString()
                var edad:Int = binding.txtedad.getText().toString().toInt()
                var c = Contacto(idcontacto,nombre,alias,edad)
                if(binding.btnagregar.text=="Agregar"){
                    db.insertar(c)
                }else{
                    db.ActualizarContacto(c)
                }
                binding.txtnombre.setText("")
                binding.txtalias.setText("")
                binding.txtedad.setText("")
                binding.btnagregar.text="Agregar"
            }
        })
        binding.btnlistar.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                intent = Intent(applicationContext,MainListar::class.java)
                startActivity(intent)
            }
        })
        //enableEdgeToEdge()
        //setContentView(R.layout.activity_main)
        /*ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }*/
    }
}