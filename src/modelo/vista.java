    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package modelo;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.JOptionPane;
import javax.swing.JOptionPane;

/**
 *
 * @author ibane
 */
public class vista {
puglic Connection conexionBD;
public final String = "db_empresa";
public final String url = String.format("jdbc:mysql://localhost:3306/%s", bd);
public final String usario = "usr_empresa";
public final String contra = "Empres@123";
public final String jdbc = "com.mysql.cj.jdbc.Drive";

public void abrir_conexion(){
try {}

    Class.forName(jdbc);
    conexionDB = DriverManager.getConnection(urlConexion,usario,contra);
    JOptionPane.showMessageDialog(null,"Conexino exitosa...", "EXITO", JOptionPane.INFORMATION_MESSAGE);
    
}catch (Exception ex){
    System.out.println("error..."+ ex,getMessage());
}
}

}
