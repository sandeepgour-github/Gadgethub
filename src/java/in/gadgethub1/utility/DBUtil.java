/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package in.gadgethub1.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author DELL
 */
public class DBUtil {
    
    private static Connection conn=null;

    public static void openConnection(String dburl, String dbusername, String dbpassword) {

        if (conn == null) {
            try {
                conn = DriverManager.getConnection(dburl, dbusername, dbpassword);
                System.out.println("gadgethub connection opened");
            } catch (SQLException ex) {
                System.out.println("exception in opening the connection."+ex.getMessage());
                
                ex.getStackTrace();
            }
        }
    }

    public static Connection provideConnection() {
        return conn;
    }

    public static void closeConnection() {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException ex) {
                System.out.println("exception in closing the connection");
                ex.getStackTrace();
            }
        }
    }

    public static void closeStatement(Statement st) {
        if (st != null) {
            try {
                st.close();
            } catch (SQLException ex) {
                System.out.println("Error in closing the statement");
                ex.getStackTrace();
            }
        }
    }

    public static void closeResultSet(ResultSet rs) {
        if (rs != null) {
            try {
                rs.close();
            } catch (SQLException ex) {
                System.out.println("Error in closing the ResultSet");
                ex.getStackTrace();
            }
        }
    }

}
