package br.iedu.ifc.farmacia.dao;

import br.edu.ifc.farmacia.bd.ConexaoBD;
import br.edu.ifc.farmacia.model.Medicamento;
import br.edu.ifc.farmacia.model.MedicamentoBuilder;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class MedicamentoDAO {
    private Connection con;

    public MedicamentoDAO() {
        this.con = ConexaoBD.getConnection();
    }
    
    public void cadastrarMedicamento(Medicamento m){
        try{
            String sql = "insert into medicamento (nome, principio_ativo,"
                    + "valor, quantidade, validade) values (?,?,?,?,?)";
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, m.getNome());
            stm.setString(2, m.getPrincipio_ativo());
            stm.setDouble(3, m.getValor());
            stm.setInt(4, m.getQuantidade());
            stm.setString(5,m.getValidade());
                        
            stm.execute();            
        }catch(SQLException ex){
            ex.printStackTrace();
        }        
    }
    
    public void atualizarMedicamento(Medicamento m){
        try{
            String sql = "update medicamento set nome=?, principio_ativo=?, valor=?, quantidade=?, validade=? where id_medicamento=?";
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, m.getNome());
            stm.setString(2, m.getPrincipio_ativo());
            stm.setDouble(3, m.getValor());
            stm.setInt(4, m.getQuantidade());
            stm.setString(5,m.getValidade());
            stm.setInt(6, m.getIdmedicamento());

            stm.execute();
        }catch(SQLException ex){
            ex.printStackTrace();
        }        
    }
    
    public void removerMedicamento(int idmedicamento){
        try{
            String sql = "delete from medicamento where id_medicamento=?";
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setInt(1, idmedicamento);
            
            stm.execute();                                
        }catch(SQLException ex){
            ex.printStackTrace();            
        }
    }
    
    public List<Medicamento> buscarTodosMedicamentos() {
        List<Medicamento> medicamentos = new ArrayList<>();
        try {
            String sql = "SELECT * FROM medicamento";
            PreparedStatement stm = con.prepareStatement(sql);
            ResultSet rs = stm.executeQuery();

            while (rs.next()) {
                Medicamento m = new MedicamentoBuilder()
                    .comId(rs.getInt("id_medicamento"))
                    .comNome(rs.getString("nome"))
                    .comPrincipioAtivo(rs.getString("principio_ativo"))
                    .comValor(rs.getDouble("valor"))
                    .comQuantidade(rs.getInt("quantidade"))
                    .comValidade(rs.getString("validade"))
                    .build();
                medicamentos.add(m);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return medicamentos;
    }
             
    public List<Medicamento> buscarPorNome(String nome) {
        List<Medicamento> medicamentos = new ArrayList<>();
        try {
            String sql = "SELECT * FROM medicamento WHERE nome LIKE ?";
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, "%" + nome + "%");
            ResultSet rs = stm.executeQuery();

            while (rs.next()) {
                Medicamento m = new MedicamentoBuilder()
                    .comId(rs.getInt("id_medicamento"))
                    .comNome(rs.getString("nome"))
                    .comPrincipioAtivo(rs.getString("principio_ativo"))
                    .comValor(rs.getDouble("valor"))
                    .comQuantidade(rs.getInt("quantidade"))
                    .comValidade(rs.getString("validade"))
                    .build();
                medicamentos.add(m);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return medicamentos;
    }
    
    public List<Medicamento> buscarPorPrincipioAtivo(String principio_ativo) {
        List<Medicamento> medicamentos = new ArrayList<>();
        try {
            String sql = "SELECT * FROM medicamento WHERE principio_ativo LIKE ?";
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setString(1, "%" + principio_ativo + "%");
            ResultSet rs = stm.executeQuery();

            while (rs.next()) {
                Medicamento m = new MedicamentoBuilder()
                    .comId(rs.getInt("id_medicamento"))
                    .comNome(rs.getString("nome"))
                    .comPrincipioAtivo(rs.getString("principio_ativo"))
                    .comValor(rs.getDouble("valor"))
                    .comQuantidade(rs.getInt("quantidade"))
                    .comValidade(rs.getString("validade"))
                    .build();
                medicamentos.add(m);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return medicamentos;
    }
    
    public Medicamento buscarMedicamentoPorId(int id) {
        Medicamento m = null;
        try {
            String sql = "SELECT * FROM medicamento WHERE id_medicamento=?";
            PreparedStatement stm = con.prepareStatement(sql);
            stm.setInt(1, id);
            ResultSet rs = stm.executeQuery();

            if (rs.next()) {
                m = new MedicamentoBuilder()
                    .comId(rs.getInt("id_medicamento"))
                    .comNome(rs.getString("nome"))
                    .comPrincipioAtivo(rs.getString("principio_ativo"))
                    .comValor(rs.getDouble("valor"))
                    .comQuantidade(rs.getInt("quantidade"))
                    .comValidade(rs.getString("validade"))
                    .build();
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return m;
    }

public List<Medicamento> buscarMedicamentosComEstoqueBaixo(int limite) {
    List<Medicamento> lista = new ArrayList<>();
    try {
        String sql = "SELECT * FROM medicamento WHERE quantidade <= ?";
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setInt(1, limite);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            Medicamento m = new Medicamento();
            m.setIdmedicamento(rs.getInt("id_medicamento"));
            m.setNome(rs.getString("nome"));
            m.setPrincipio_ativo(rs.getString("principio_ativo"));
            m.setValor(rs.getDouble("valor"));
            m.setQuantidade(rs.getInt("quantidade"));
            m.setValidade(rs.getString("validade"));
            lista.add(m);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return lista;
}

}

