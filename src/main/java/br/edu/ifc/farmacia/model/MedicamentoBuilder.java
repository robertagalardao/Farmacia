/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifc.farmacia.model;

/**
 *
 * @author celia
 */
public class MedicamentoBuilder {
    
    private Medicamento medicamento;

    public MedicamentoBuilder() {
        medicamento = new Medicamento();
    }

    public MedicamentoBuilder comId(int id) {
        medicamento.setIdmedicamento(id);
        return this;
    }

    public MedicamentoBuilder comNome(String nome) {
        medicamento.setNome(nome);
        return this;
    }

    public MedicamentoBuilder comPrincipioAtivo(String principio) {
        medicamento.setPrincipio_ativo(principio);
        return this;
    }

    public MedicamentoBuilder comValor(double valor) {
        medicamento.setValor(valor);
        return this;
    }

    public MedicamentoBuilder comQuantidade(int quantidade) {
        medicamento.setQuantidade(quantidade);
        return this;
    }

    public MedicamentoBuilder comValidade(String validade) {
        medicamento.setValidade(validade);
        return this;
    }

    public Medicamento build() {
        return medicamento;
    }
}


