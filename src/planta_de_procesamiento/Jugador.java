/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package planta_de_procesamiento;

/**
 *
 * @author pc
 */
public class Jugador {
    private String nombre;
    private int edad;
    private int id;
    private int id_rol;
    private String rol;
    private byte[] tabla_t;
    private byte[] tabla_f;
    public Jugador (String nombre,int id,int id_rol,byte[] tabla_t,byte[] tabla_f){
        this.nombre=nombre;
        
        this.id=id;
        this.id_rol=id_rol;
        traductor(id_rol);
        this.tabla_t=tabla_t;
        this.tabla_f=tabla_f;
    }
    @Override
    public String toString(){
        return "nombre: "+nombre + 
                " edad: "+ edad+
                " numero de uniforme: "+id+
                " rol"+ rol
                ;
    }
    public String getnombre(){
        return nombre;
    }
    public int getedad(){
        return edad;
    }
    public int getnumcamisa(){
        return id;
    }
    public String getrol(){
        return rol;
    }
    public byte[] gettabla_t(){
        return tabla_t;
    }
    public byte[] gettabla_f(){
        return tabla_f;
    }
    public void traductor(int x){
        if(x==1){
            rol="armador";
        }
        if(x==2){
            rol="libero";
            
        }
        if(x==3){
            rol="atacante punta";
        }
        if(x==4){
            rol="atacante central";
        }
        if(x==5){
            rol="atacante opuesto";
        }
    }
}
