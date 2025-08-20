package br.edu.ifc.farmacia.bd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBD {
    private static final String USUARIO = "root";
    private static final String SENHA = "Aleke1213@G";
    private static final String URL = "jdbc:mysql://localhost:3306/farmacia";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    private static Connection conexao;

    private ConexaoBD() {} 

    public static Connection getConnection() {
        if (conexao == null) {
            try {
                Class.forName(DRIVER);
                conexao = DriverManager.getConnection(URL, USUARIO, SENHA);
                System.out.println("Conexão com banco estabelecida.");
            } catch (ClassNotFoundException | SQLException e) {
                System.out.println("Erro na conexão: " + e.getMessage());
                e.printStackTrace();
            }
        }
        return conexao;
    }
}
