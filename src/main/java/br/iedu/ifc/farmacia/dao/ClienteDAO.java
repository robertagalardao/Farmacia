package br.iedu.ifc.farmacia.dao;

import br.edu.ifc.farmacia.bd.ConexaoBD;
import br.edu.ifc.farmacia.model.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {
   private Connection con;
   
   public ClienteDAO(){
       this.con = ConexaoBD.getConnection();
   }
   
public void cadastrarCliente(Cliente cliente){
    try {
        String sql = "INSERT INTO cliente (nome, cpf, telefone) VALUES (?, ?, ?)";
        PreparedStatement stm = con.prepareStatement(sql);
        stm.setString(1, cliente.getNome());
        stm.setString(2, cliente.getCpf());      
        stm.setString(3, cliente.getTelefone()); 
        stm.execute();
    } catch (SQLException ex) {
        ex.printStackTrace();
    }    
}  


public void atualizarCliente(Cliente cliente){
    try {
        String sql = "UPDATE cliente SET nome=?, telefone=? WHERE id_cliente=?";
        PreparedStatement stm = con.prepareStatement(sql);
        stm.setString(1, cliente.getNome());
        stm.setString(2, cliente.getTelefone());
        stm.setInt(3, cliente.getId_cliente());
        stm.executeUpdate();
    } catch (SQLException ex) {
        ex.printStackTrace();
    }       
}

public void removerCliente(int idcliente){
    try{
        String sql = "DELETE FROM cliente WHERE id_cliente=?";
        PreparedStatement stm = con.prepareStatement(sql);
        stm.setInt(1, idcliente);
        stm.executeUpdate(); 
    }catch(SQLException ex){
        ex.printStackTrace();            
    }
}

public List buscarTodosCliente(){
    ResultSet rs = null;
    List<Cliente> cliente = new ArrayList<>();
    try {
        String sql = "SELECT * FROM cliente";
        PreparedStatement stm = con.prepareStatement(sql);
        rs = stm.executeQuery();
        while (rs.next()) {
            Cliente c = new Cliente();
            c.setId_cliente(rs.getInt("id_cliente"));
            c.setNome(rs.getString("nome"));
            c.setCpf(rs.getString("cpf"));          
            c.setTelefone(rs.getString("telefone")); 
            cliente.add(c);
        }
    } catch (SQLException ex) {
        ex.printStackTrace();
    }
    return cliente;
}

public List<Cliente> buscarPorNome(String nome) {
    ResultSet rs = null;
    List<Cliente> clientes = new ArrayList<>();
    try {
        String sql = "SELECT * FROM cliente WHERE nome LIKE ?";
        PreparedStatement stm = con.prepareStatement(sql);
        stm.setString(1, "%" + nome + "%");

        rs = stm.executeQuery();
        while (rs.next()) {
            Cliente c = new Cliente();
            c.setId_cliente(rs.getInt("id_cliente"));
            c.setNome(rs.getString("nome"));
            c.setCpf(rs.getString("cpf"));          
            c.setTelefone(rs.getString("telefone")); 
            clientes.add(c);
        }
    } catch (SQLException ex) {
        ex.printStackTrace();
    }
    return clientes;
}

public Cliente buscarClientePorId(int id) {
    Cliente cliente = null;
    try {
        String sql = "SELECT * FROM cliente WHERE id_cliente = ?";
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setInt(1, id);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            cliente = new Cliente();
            cliente.setId_cliente(rs.getInt("id_cliente"));
            cliente.setNome(rs.getString("nome"));
            cliente.setCpf(rs.getString("cpf"));
            cliente.setTelefone(rs.getString("telefone"));
        }

        rs.close();
        stmt.close();

    } catch (Exception e) {
        System.out.println("Erro ao buscar cliente por ID: " + e.getMessage());
    }

    return cliente;
}

}