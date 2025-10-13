/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package planta_de_procesamiento;

import java.util.List;
import javax.swing.JTable;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author pc
 */
public class crudTest {
    
    public crudTest() {
    }

    @Test
    public void testInsertar() {
        
        int id_jugador = 10;
        int id = 1;
        String nombre = "Santiago";
        int edad = 21;
        String rol = "armador";
        byte[] tabla_t ={1,2,3};
        byte[] tabla_f = {4,5,6};
        try{
        crud instance = new crud();
        instance.insertar(id_jugador, id, nombre, edad, rol, tabla_t, tabla_f);
        }catch(Exception e){
            fail("error al insertar datos");
        }
    }

    @Test
    public void testLeer() {
        String [] lista_tablas={"prin","inf","men","juv","may"};
        try{
        for(int i =0;i<5;i++){
            String tabla=lista_tablas[i];
            crud instance = new crud();
            instance.leer(tabla);
        }
        }catch(Exception e){
            fail("error al leer la tabla");
        }
    }

    @Test
    public void testActualizar() {
        
        int edad = 21;
        int id = 1;
        byte[] tabla_t = {4,5,6};
        byte[] tabla_f = {1,2,3};
        try{
        crud.actualizar(edad, id, tabla_t, tabla_f);
        }catch(Exception e){
            fail("error al actualizar jugador");
        }
    }

    @Test
    public void testEliminar() {
        
        String nombre = "Santiago";
        crud instance = new crud();
        try{
        instance.eliminar(nombre);
        }catch(Exception e){
            fail("fallo al eliminar al jugador");
        }
    }

    @Test
    public void testConsultar_jugadores() {
        System.out.println("consultar_jugadores");
        String nombre = "Santiago";
        String inicial = "may";
        crud instance = new crud();
        try{
        instance.consultar_jugadores(nombre, inicial);
        }catch(Exception e){
        fail("The test case is a prototype.");
        }
    }

    @Test
    public void testComparar() {
        System.out.println("comparar");
        int id_rol = 3;
        String inicial ="inf" ;
        crud instance = new crud();
        try{
        instance.comparar(id_rol, inicial);
        }catch (Exception e){
            fail("error al importar las graficas");
        }
    }

    @Test
    public void testAutenticador() {
        String usuario = "superusuario";
        String contraseña = "Principal";
        crud instance = new crud();
        boolean expResult = true;
        try{
        boolean result = instance.autenticador(usuario, contraseña);
        assertEquals(expResult, result);
        }catch (Exception e){
            fail("error con la autenticacion de usuario");
        }
    }

    @Test
    public void testAñadidor_y_encriptador() {
        
        String rol_entrante = "entrenador principal";
        String nombre = "andres";
        String apellido = "clitorinares";
        String usuario = "andresclix";
        String contraseña = "Parasite27.";
        String rol = "estadista";
        crud instance = new crud();
        try{
        instance.añadidor(rol_entrante, nombre, apellido, usuario, contraseña, rol);
        }catch (Exception e ){
            fail("fallo al generar afiliado");
                   
        }
    }

    
    

   
    

    @Test
    public void testDeterminador_y_ID() {
        
        String rol = "armador";
        try{
        crud instance = new crud();
        instance.determinador(rol);
        instance.getidrol();
        }catch(Exception e){
            fail("fallo al generar ID");
        }
    }

    

    

  
    
    
}
