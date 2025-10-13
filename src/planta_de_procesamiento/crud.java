   /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package planta_de_procesamiento;

import java.sql.*;
import java.util.*;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import org.mindrot.jbcrypt.BCrypt;
/**
 *
 * @author pc
 */
public class crud {
    private int id_rol;
    private String rol;
    private DefaultTableModel tabla= new DefaultTableModel();
    private JTable mostrar; 
    private Jugador listado; 
    private List <byte[]> lista_tecnica= new ArrayList<>();
    private List <byte[]> lista_fisica= new ArrayList<>();
    
    
    public void insertar(int id_jugador,int id,String nombre, int edad, String rol, byte[] tabla_t,byte[] tabla_f){
        String query="insert into jugadores (id_jugador,nombre,edad) values(?,?,?)";
        String comando1="insert into infantil (id,id_jugador,id_rol,tabla_f,tabla_t) values(?,?,?,?,?)";
        String comando2="insert into menores (id,id_jugador,id_rol,tabla_f,tabla_t) values(?,?,?,?,?)";
        String comando3="insert into juvenil (id,id_jugador,id_rol,tabla_f,tabla_t) values(?,?,?,?,?)";
        String comando4="insert into mayores (id,id_jugador,id_rol,tabla_f,tabla_t) values(?,?,?,?,?)";
        
        try{
            Connection con=almacenar_graficas.conectar();
            PreparedStatement ps= con.prepareStatement(query,Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1,id_jugador);
            ps.setString(2,nombre);
            ps.setInt(3,edad);
            ps.executeUpdate();

        ResultSet clavegenerada = ps.getGeneratedKeys();
        if (clavegenerada.next()) {
            id_jugador = clavegenerada.getInt(1);
        }
            System.out.println(id_jugador);   
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
        
        if(edad>=12 && edad<=14){
            
        try{
            Connection con=almacenar_graficas.conectar();
            PreparedStatement ps= con.prepareStatement(comando1);
            ps.setInt(1,id);
            ps.setInt(2,id_jugador);
            determinador(rol);
            System.out.println(id_rol);
            ps.setInt(3, id_rol);
            ps.setBytes(4, tabla_f);
            ps.setBytes(5,tabla_t);    
            ps.executeUpdate();
            System.out.println("dato ingresado con exito");
            
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
        
    }else if(edad>=15 && edad<=16){
            
        try{
            Connection con=almacenar_graficas.conectar();
            PreparedStatement ps= con.prepareStatement(comando2);
            ps.setInt(1,id);
            ps.setInt(2,id_jugador);
            determinador(rol);
            ps.setInt(3, id_rol);
            ps.setBytes(4, tabla_f);
            ps.setBytes(5,tabla_t);    
            ps.executeUpdate();
            System.out.println("dato ingresado con exito");
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
        }else if(edad>=17 &&edad<=19){
           try{
            Connection con=almacenar_graficas.conectar();
            PreparedStatement ps= con.prepareStatement(comando3);
            ps.setInt(1,id);  
            ps.setInt(2,id_jugador);
            determinador(rol);
            ps.setInt(3, id_rol);
            ps.setBytes(4, tabla_f);
            ps.setBytes(5,tabla_t);    
            ps.executeUpdate();
            System.out.println("dato ingresado con exito");
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        } 
        }else if(edad>=20){
            try{
            Connection con=almacenar_graficas.conectar();
            PreparedStatement ps= con.prepareStatement(comando4);
            ps.setInt(1,id);
            ps.setInt(2,id_jugador);
            determinador(rol);
            ps.setInt(3, id_rol);
            ps.setBytes(4, tabla_f);
            ps.setBytes(5,tabla_t);    
            ps.executeUpdate();
            System.out.println("dato ingresado con exito");
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
        }
}
    public void leer(String inicial){
        String query= "select * from jugadores";
        String comando1="select * from infantil";
        String comando2= "select * from menores";
        String comando3="select * from juvenil";
        String comando4="select * from mayores";
        
        try{
            Connection con=almacenar_graficas.conectar();
            if(inicial=="prin"){
                PreparedStatement ps= con.prepareStatement(query);
                ResultSet rs = ps.executeQuery();
                ResultSetMetaData datos=rs. getMetaData();
                int columnas= datos.getColumnCount();
                //filas
                for (int i=1;i<=columnas;i++){
                    tabla.addColumn(datos.getColumnName(i));
                    
                }
                
                //columnas
                while(rs.next()){
                    Object[] filas= new Object[columnas];
                    for (int i =1;i<=columnas;i++){
                        filas[i-1]=rs.getObject(i);
                    }
                    tabla.addRow(filas);
                }
            }
            if(inicial=="inf"){
                PreparedStatement ps= con.prepareStatement(comando1);
                ResultSet rs = ps.executeQuery();
                ResultSetMetaData datos=rs. getMetaData();
                int columnas= datos.getColumnCount();
                //filas
                for (int i=1;i<=columnas;i++){
                    tabla.addColumn(datos.getColumnName(i));
                    
                }
                
                //columnas
                while(rs.next()){
                    Object[] filas= new Object[columnas];
                    for (int i =1;i<=columnas;i++){
                        filas[i-1]=rs.getObject(i);
                    }
                    tabla.addRow(filas);
                }
                
            }
             
            if (inicial=="men"){
                    PreparedStatement ps= con.prepareStatement(comando2);
                ResultSet rs = ps.executeQuery();
                ResultSetMetaData datos=rs. getMetaData();
                int columnas= datos.getColumnCount();
                //filas
                for (int i=1;i<=columnas;i++){
                    tabla.addColumn(datos.getColumnName(i));
                    
                }
                
                //columnas
                while(rs.next()){
                    Object[] filas= new Object[columnas];
                    for (int i =1;i<=columnas;i++){
                        filas[i-1]=rs.getObject(i);
                    }
                    tabla.addRow(filas);
                }
                }
            if (inicial=="juv"){
                PreparedStatement ps= con.prepareStatement(comando3);
                ResultSet rs = ps.executeQuery();
                ResultSetMetaData datos=rs. getMetaData();
                int columnas= datos.getColumnCount();
                //filas
                for (int i=1;i<=columnas;i++){
                    tabla.addColumn(datos.getColumnName(i));
                    
                }
                
                //columnas
                while(rs.next()){
                    Object[] filas= new Object[columnas];
                    for (int i =1;i<=columnas;i++){
                        filas[i-1]=rs.getObject(i);
                    }
                    tabla.addRow(filas);
                }
            }
            if (inicial=="may"){
                PreparedStatement ps= con.prepareStatement(comando4);
                ResultSet rs = ps.executeQuery();
                ResultSetMetaData datos=rs. getMetaData();
                int columnas= datos.getColumnCount();
                //filas
                for (int i=1;i<=columnas;i++){
                    tabla.addColumn(datos.getColumnName(i));
                    
                }
                
                //columnas
                while(rs.next()){
                    Object[] filas= new Object[columnas];
                    for (int i =1;i<=columnas;i++){
                        filas[i-1]=rs.getObject(i);
                    }
                    tabla.addRow(filas);
                }
            }
            
            
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    public static void actualizar(int edad,int id, byte[] tabla_t,byte[] tabla_f){
        String comando1="update infantil set tabla_t=?,tabla_f=? where id=?";
        String comando2="update menores set tabla_t=?,tabla_f=? where id=?";
        String comando3="update juvenil set tabla_t=?,tabla_f=? where id=?";
        String comando4="update mayores set tabla_t=?,tabla_f=? where id=?";
        try{
                Connection con = almacenar_graficas.conectar();
        if (edad>=12 && edad<=14){
              
                PreparedStatement ps= con.prepareStatement(comando1);
                ps.setBytes(1,tabla_t);
                ps.setBytes(2,tabla_f);  
                ps.setInt(3,id);
                ps.executeUpdate();
              
        }
        if (edad>=15 && edad<=16){
            
                PreparedStatement ps= con.prepareStatement(comando2);
                ps.setBytes(1,tabla_t);
                ps.setBytes(2,tabla_f);
                ps.setInt(3,id);
                ps.executeUpdate();
        }
        if (edad>=17 && edad<=19){
           
                PreparedStatement ps= con.prepareStatement(comando3);
                ps.setBytes(1,tabla_t);
                ps.setBytes(2,tabla_f);
                ps.setInt(3,id);
                ps.executeUpdate();
              
        }
        if (edad>=20){
            
                PreparedStatement ps= con.prepareStatement(comando4);
                ps.setBytes(1,tabla_t);
                ps.setBytes(2,tabla_f);
                ps.setInt(3,id);
                ps.executeUpdate();
              
        }
        
    }catch(SQLException ex){
                ex.printStackTrace();
                }
    }
    public void eliminar(String nombre){
        String query=" delete from jugadores where nombre =? ";
        try{
            Connection con = almacenar_graficas.conectar();
            PreparedStatement ps= con.prepareStatement(query);
            ps.setString(1, nombre);
            ps.executeUpdate();
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    public void consultar_jugadores(String nombre,String inicial){
        
              String query="";
              if(inicial=="inf"){
                  query= "select jugadores.nombre,infantil.* "+"from jugadores "+"join infantil on jugadores.id_jugador=infantil.id_jugador "+"where nombre=?";
                  try{
                   Connection conectar= almacenar_graficas.conectar();
                   PreparedStatement ps=conectar.prepareStatement(query);
                   ps.setString(1,nombre);
                   ResultSet rs= ps.executeQuery();
                   while (rs.next()){
                       String n=rs.getString("nombre");
                       int numcamisa  =rs.getInt("id");
                       int rol=rs.getInt("id_rol");
                       byte[] tabla_t=rs.getBytes("tabla_t");
                       byte[] tabla_f=rs.getBytes("tabla_f");
                       listado= new Jugador(n,numcamisa,rol,tabla_t,tabla_f);
                   }
                   
               }catch(SQLException e){
                   e.printStackTrace();
               }
                  
              }
              if (inicial=="men"){
                  query= "select jugadores.nombre,menores.* "+"from jugadores "+"join menores on jugadores.id_jugador=menores.id_jugador "+"where nombre=?";
                  try{
                   Connection conectar= almacenar_graficas.conectar();
                   PreparedStatement ps=conectar.prepareStatement(query);
                   ps.setString(1,nombre);
                   ResultSet rs= ps.executeQuery();
                   while (rs.next()){
                       String n=rs.getString("nombre");
                       int numcamisa  =rs.getInt("id");
                       int rol=rs.getInt("id_rol");
                       byte[] tabla_t=rs.getBytes("tabla_t");
                       byte[] tabla_f=rs.getBytes("tabla_f");
                       listado= new Jugador(n,numcamisa,rol,tabla_t,tabla_f);
                   }
                   
               }catch(SQLException e){
                   e.printStackTrace();
               }
              }
              if (inicial=="juv"){
                  query= "select jugadores.nombre,juvenil.* "+"from jugadores "+"join juvenil on jugadores.id_jugador=juvenil.id_jugador "+"where nombre=?";
                  try{
                   Connection conectar= almacenar_graficas.conectar();
                   PreparedStatement ps=conectar.prepareStatement(query);
                   ps.setString(1,nombre);
                   ResultSet rs= ps.executeQuery();
                   while (rs.next()){
                       String n=rs.getString("nombre");
                       int numcamisa  =rs.getInt("id");
                       int rol=rs.getInt("id_rol");
                       byte[] tabla_t=rs.getBytes("tabla_t");
                       byte[] tabla_f=rs.getBytes("tabla_f");
                       listado= new Jugador(n,numcamisa,rol,tabla_t,tabla_f);
                   }
                   
               }catch(SQLException e){
                   e.printStackTrace();
               }
              }
              if(inicial=="may"){
                  query="select jugadores.nombre,mayores.* "+"from jugadores "+"join mayores on jugadores.id_jugador=mayores.id_jugador "+"where nombre=?";
                  try{
                   Connection conectar= almacenar_graficas.conectar();
                   PreparedStatement ps=conectar.prepareStatement(query);
                   ps.setString(1,nombre);
                   ResultSet rs= ps.executeQuery();
                   while (rs.next()){
                       String n=rs.getString("nombre");
                       int numcamisa  =rs.getInt("id");
                       int rol=rs.getInt("id_rol");
                       byte[] tabla_t=rs.getBytes("tabla_t");
                       byte[] tabla_f=rs.getBytes("tabla_f");
                       listado= new Jugador(n,numcamisa,rol,tabla_t,tabla_f);
                   }
                   
               }catch(SQLException e){
                   e.printStackTrace();
               }
              }
              if (inicial=="prin"){
                  JOptionPane.showMessageDialog(null, "porfavor seleccione una categoria para buscar ","alerta",JOptionPane.WARNING_MESSAGE);
              }
                
        
    }
    
    public void comparar(int id_rol, String inicial){
        
            if(inicial=="inf"){
                String query="select tabla_t,tabla_f from infantil where id_rol=?";
                
               try{
                   Connection conectar= almacenar_graficas.conectar();
                   PreparedStatement ps=conectar.prepareStatement(query);
                   ps.setInt(1, id_rol);
                   ResultSet rs= ps.executeQuery();
                   while(rs.next()){
                       byte[] tabla_tecnica=rs.getBytes("tabla_t");
                       byte[] tabla_fisica=rs.getBytes("tabla_f");
                       
                       lista_tecnica.add(tabla_tecnica);
                       lista_fisica.add(tabla_fisica);
                       
                       
                   }
                   
               }catch(SQLException e){
                   e.printStackTrace();
               }
            }
            if(inicial=="men"){
                String query="select tabla_t,tabla_f from menores where id_rol=?";
                
               try{
                   Connection conectar= almacenar_graficas.conectar();
                   PreparedStatement ps=conectar.prepareStatement(query);
                   ps.setInt(1, id_rol);
                   ResultSet rs= ps.executeQuery();
                   while(rs.next()){
                       byte[] tabla_tecnica=rs.getBytes("tabla_t");
                       byte[] tabla_fisica=rs.getBytes("tabla_f");
                       
                       lista_tecnica.add(tabla_tecnica);
                       lista_fisica.add(tabla_fisica);
                       
                   }
                   
               }catch(SQLException e){
                   e.printStackTrace();
               }
            }
            
            if(inicial=="juv"){
                String query="select tabla_t,tabla_f from juvenil where id_rol=?";
                
               try{
                   Connection conectar= almacenar_graficas.conectar();
                   PreparedStatement ps=conectar.prepareStatement(query);
                   ps.setInt(1, id_rol);
                   ResultSet rs= ps.executeQuery();
                   while(rs.next()){
                       byte[] tabla_tecnica=rs.getBytes("tabla_t");
                       byte[] tabla_fisica=rs.getBytes("tabla_f");
                       
                       lista_tecnica.add(tabla_tecnica);
                       lista_fisica.add(tabla_fisica);
                       
                   }
                   
               }catch(SQLException e){
                   e.printStackTrace();
               }
            }
            if(inicial=="may"){
                String query="select tabla_t,tabla_f from mayores where id_rol=?";
                
               try{
                   Connection conectar= almacenar_graficas.conectar();
                   PreparedStatement ps=conectar.prepareStatement(query);
                   ps.setInt(1, id_rol);
                   ResultSet rs= ps.executeQuery();
                   while(rs.next()){
                       byte[] tabla_tecnica=rs.getBytes("tabla_t");
                       byte[] tabla_fisica=rs.getBytes("tabla_f");
                       
                       lista_tecnica.add(tabla_tecnica);
                       lista_fisica.add(tabla_fisica);
                       
                   }
                   
               }catch(SQLException e){
                   e.printStackTrace();
               }
            }
           if(inicial=="prin"){
               JOptionPane.showMessageDialog(null,"porfavor seleccione una categoria ","alerta",JOptionPane.WARNING_MESSAGE);
           } 
            
    }
    //autenticador de contraseñas
    public boolean autenticador (String usuario, String contraseña){
              Connection con = almacenar_graficas.conectar();
              try{
              PreparedStatement ps= con.prepareStatement("select contraseña from entrenadores where usuario= ?");
              ps.setString(1,usuario);
                      ResultSet rs= ps.executeQuery();
              if(rs.next()){
                  String contraseñaProcesada=rs.getString("contraseña");
                  
                  if(BCrypt.checkpw(contraseña,contraseñaProcesada)){
                      return true;
                  }else{
                      JOptionPane.showMessageDialog(null,"datos no registrados y/o invalidos ","alerta", JOptionPane.WARNING_MESSAGE);
                      return false;
                  }
              }else{
                   JOptionPane.showMessageDialog(null,"datos no registrados y/o invalidos ","alerta", JOptionPane.WARNING_MESSAGE);
                      return false;
              }
              }catch(SQLException ex){
                  ex.printStackTrace();
              }
           return false;   
    }
    public void añadidor(String rol_entrante, String nombre, String apellido, String usuario, String contraseña,String rol){
        Connection con= almacenar_graficas.conectar();
        
        if("entrenador principal".equals(rol_entrante)){
        try{
            PreparedStatement ps= con.prepareStatement("insert into entrenadores (usuario,contraseña,rol,nombre,apellido) values(?,?,?,?,?)");
            ps.setString(1, usuario);
            ps.setString(2, contraseña);
            ps.setString(3, rol);
            ps.setString(4, nombre);
            ps.setString(5, apellido);
            ps.executeUpdate();
        }catch(SQLException ex){
            ex.printStackTrace();
        }
        }else{
            JOptionPane.showMessageDialog(null,"Usted no posee los permisos necesarios para poder añadir usuarios","alerta",JOptionPane.WARNING_MESSAGE);
        }
    }
    
    public static String encriptador(String contraseña){
        return BCrypt.hashpw(contraseña,BCrypt.gensalt(12));
    }
    
    //procesos extra que hace el CRUD
    
    public List<byte[]> mostrar_graficas_t(){
    
    return lista_tecnica;
}
     public List<byte[]> mostrar_graficas_f(){
    
    return lista_fisica;
}
    public void determinador (String rol){
        if ("armador".equals(rol)){
            id_rol=1;
            }
        else if ("libero".equals(rol)){
            id_rol=2;
            }
        else if("atacante punta".equals(rol)){
            id_rol=3;
            }
        else if("atacante central".equals(rol)){
            id_rol=4;
            }
        else if("atacante opuesto".equals(rol)){
            id_rol=5;
            }
    
    }
    public int getidrol(){
        return id_rol;
    }
    
    public JTable mostrartabla(){
    mostrar= new JTable(tabla);
    return mostrar;

    }
    public Jugador getjugador(){
        return listado;
    }
    
}

