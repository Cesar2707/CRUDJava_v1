package org.crud.empleado;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Crud_empleado {
	
	static Connection connection = null;
	static String driver = "oracle.jdbc.driver.OracleDriver";
	static String URL ="jdbc:oracle:thin:@localhost:1521:orcl";
	
	public static void connectDatabaseOracle() throws IOException,SQLException{
		try{
			Class.forName(driver).newInstance();
			System.out.println("CARGO DRIVER CORRECTAMENTE: ojdbc8.jar");
		}catch(Exception e) {
			System.out.println("Exception: "+ e.getMessage());
		}
		try {
			connection = DriverManager.getConnection(URL, "system","Cesar25garcia");
			System.out.println("REALIZO CONECION CORRECTAMENTE: Oracle19c");
		}catch(Exception e) {
			System.out.println("Exception: "+ e.getMessage());
		}
	}
	public static void addEmpleado(int id, String nombre, String apepat, String email, double salario, String comentario) throws IOException,SQLException{
		try {
			connectDatabaseOracle();
			String sql = "INSERT INTO EMPLEADO(ID,NOMBRE,APEPAT,EMAIL,SALARIO,COMENTARIO) VALUES (?,?,?,?,?,?)";
			PreparedStatement ps = connection.prepareStatement(sql);
			
			ps.setInt(1,id);
			ps.setString(2,nombre);
			ps.setString(3,apepat);
			ps.setString(4,email);
			ps.setDouble(5,salario);
			ps.setString(6,comentario);
			ps.executeQuery();
			
			System.out.println("Se agrego el registro: " +id+" "+nombre+" "+apepat+" "+email+" "+salario+" "+comentario);
		}catch (Exception e) {
			System.out.println("Exception: " + e.getMessage());
		}finally{
			connection.close();
		}
	}
	
	public static void modificarEmpleado(String nombre, String apepat, String email, double salario, String comentario,int id) throws IOException,SQLException{
		try {
			//CONEXION
			connectDatabaseOracle();
			
			//QUERY
			//PARAMETROS: ALIAS a, Parameter p, ?, :p}
			String sql = "UPDATE EMPLEADO SET NOMBRE = ?,APEPAT = ?,EMAIL = ?,SALARIO = ?,COMENTARIO = ? WHERE ID = ?";
			
			PreparedStatement ps = connection.prepareStatement(sql);
			
			ps.setString(1,  nombre);
			ps.setString(2,apepat);
			ps.setString(3,email);
			ps.setDouble(4,salario);
			ps.setString(5,comentario);
			ps.setInt(6, id);
			
			ps.executeQuery();
			System.out.println("MODIFICO EL REGISTRO: " + id + "," + nombre+" "+apepat+" "+email+" "+salario+" "+comentario);
			
		}catch(Exception e) {
			System.out.println("Exception: " + e.getMessage());
		}finally{
			connection.close();
		}
	}
	
	public static void eliminarEmpleado(int id)throws IOException,SQLException{
		try {
			//CONEXION
			connectDatabaseOracle();
			
			//QUERY
			//PARAMETROS: ALIAS a, Parameter p, ?, :p}
			String sql = "DELETE FROM EMPLEADO WHERE ID = ?";
			
			PreparedStatement ps = connection.prepareStatement(sql);
			ps.setInt(1, id);
			
			ps.executeQuery();
			System.out.println("ELIMINO EL REGISTRO: " + id + "," + id);
			
		}catch(Exception e) {
			System.out.println("Exception: " + e.getMessage());
		}finally{
			connection.close();
		}
	}
	
	public static void consultaEmpleado (int id) throws IOException,SQLException{
		try {
			//CONEXION
			connectDatabaseOracle();
			
			//QUERY
			//PARAMETROS: ALIAS a, Parameter p, ?, :p}
			String sql = "SELECT * FROM EMPLEADO WHERE ID = ?";
			
			PreparedStatement ps = connection.prepareStatement(sql);
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				System.out.println(rs.getInt("id")+","+rs.getString("nombre"));
			}		
		}catch(Exception e) {
			System.out.println("Exception: " + e.getMessage());
		}finally{
			connection.close();
		}
	}
	
	
	public static void consultaGeneralEmpleado () throws IOException,SQLException{
		try {
			//CONEXION
			connectDatabaseOracle();
			
			//QUERY
			//PARAMETROS: ALIAS a, Parameter p, ?, :p}
			String sql = "SELECT * FROM EMPLEADO";
			
			PreparedStatement ps = connection.prepareStatement(sql);
			
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				System.out.println(rs.getInt("id")+","+rs.getString("nombre"));
			}		
		}catch(Exception e) {
			System.out.println("Exception: " + e.getMessage());
		}finally{
			connection.close();
		}
	}
	
	
	public static void main(String[] args) throws IOException,SQLException {
		connectDatabaseOracle();
		
		/*addEmpleado(1,"Mario","Martinez","mario12@gmail.com",2550.0,"Se le pago");
		addEmpleado(2,"Katia","Quiroz","katy1@gmail.com",1500.0,"Se le pago");
		addEmpleado(3,"Yahir","Mare","mar14@gmail.com",5000.0,"Se le pago");*/
		
		//modificarEmpleado("Juan","Perez","juan24@gmail.com",22000.0,"Se debe",1);
		//eliminarEmpleado(1);
		//consultaEmpleado(3);
		consultaGeneralEmpleado();
	}
}
