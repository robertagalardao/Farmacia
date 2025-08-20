
package br.edu.ifc.farmacia.strategy;

import br.edu.ifc.farmacia.model.Medicamento;
import br.iedu.ifc.farmacia.dao.MedicamentoDAO;
import java.util.List;

public class BuscaPorNome implements BuscaStrategy {
    
     @Override
    public List<Medicamento> buscar(String termo) {
        MedicamentoDAO dao = new MedicamentoDAO();
        return dao.buscarPorNome(termo);
    }
}
