package pe.edu.upn.myksqlitecontactos

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.widget.Toast

class Conexion(var context: Context) : SQLiteOpenHelper(context, "ContactoBD", null, 1){
    override fun onCreate(db: SQLiteDatabase) {
        val createTable: String = "CREATE TABLE Contacto ("+
                " idcontacto INTEGER PRIMARY KEY AUTOINCREMENT," +
                " nombre VARCHAR(256)," +
                " alias VARCHAR(256),"+
                " edad INTEGER)"
        db.execSQL(createTable)
    }
    fun insertar(c : Contacto){
        val db = this.writableDatabase
        var contacto = ContentValues()
        contacto.put("nombre",c.nombre)
        contacto.put("alias",c.alias)
        contacto.put("edad",c.edad)
        var result = db.insert("Contacto",null,contacto)
        if(result == -1.toLong())
            Toast.makeText(context,"Error",Toast.LENGTH_SHORT).show()
        else
            Toast.makeText(context,"Almacenado correctamente",Toast.LENGTH_SHORT).show()
    }
    fun ListaContactos() : ArrayList<Contacto>{
        var list:ArrayList<Contacto> = ArrayList<Contacto>()
        val db = this.readableDatabase
        val query = "Select * from Contacto"
        val result = db.rawQuery(query,null)
        if(result.moveToFirst()){
            do {
                var idcontacto = result.getInt(0).toInt()
                var nombre = result.getString(1).toString()
                var alias = result.getString(2).toString()
                var edad = result.getInt(3).toInt()
                var c:Contacto=Contacto(idcontacto,nombre,alias,edad)
                list.add(c)
            }while (result.moveToNext())
        }
        result.close()
        db.close()
        return list
    }
    fun EliminarContacto(idcontacto:Int){
        val db = this.writableDatabase
        db.delete("Contacto","idcontacto=?",arrayOf(idcontacto.toString()))
        db.close()
        Toast.makeText(context,"Eliminado correctamente",Toast.LENGTH_SHORT).show()
    }
    override fun onUpgrade(db: SQLiteDatabase, versionanterior: Int, versionactual: Int) {
        db.execSQL("DROP TABLE IF EXISTS Contacto")
        onCreate(db)
    }
    fun ActualizarContacto( c:Contacto) {
        val db = this.writableDatabase
        val query = "Update Contacto set nombre='"+c.nombre+"',alias='"+c.alias+"', edad="+c.edad+" where idcontacto="+c.idcontacto
        db.execSQL(query)
        db.close()
        Toast.makeText(context,"Modificado correctamente",Toast.LENGTH_SHORT).show()
    }
}