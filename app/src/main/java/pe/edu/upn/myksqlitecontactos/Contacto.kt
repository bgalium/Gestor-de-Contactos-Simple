package pe.edu.upn.myksqlitecontactos

class Contacto {
    var idcontacto:Int = 0
    var nombre: String=""
    var alias:String = ""
    var edad:Int = 0
    constructor(idcontacto_:Int,nombre_:String,alias_:String,edad_:Int){
        this.idcontacto = idcontacto_
        this.nombre = nombre_
        this.alias = alias_
        this.edad = edad_
    }
}