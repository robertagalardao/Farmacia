
package br.edu.ifc.farmacia.strategy;
import br.edu.ifc.farmacia.model.Medicamento;
import java.util.List;

public interface BuscaStrategy {
    List<Medicamento> buscar(String termo);
}
