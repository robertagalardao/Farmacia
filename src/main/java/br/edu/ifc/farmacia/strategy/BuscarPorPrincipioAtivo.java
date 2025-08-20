/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifc.farmacia.strategy;

import br.edu.ifc.farmacia.model.Medicamento;
import br.iedu.ifc.farmacia.dao.MedicamentoDAO;
import java.util.List;

/**
 *
 * @author celia
 */
public class BuscarPorPrincipioAtivo implements BuscaStrategy{
    @Override
    public List<Medicamento> buscar(String termo) {
        MedicamentoDAO dao = new MedicamentoDAO();
        return dao.buscarPorPrincipioAtivo(termo);
    }
}
