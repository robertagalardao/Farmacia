package br.edu.ifc.farmacia.model;

public class Medicamento {

    private int idmedicamento;
    private String nome;
    private String principio_ativo;
    private double valor;
    private int quantidade;
    private String validade; 

    public Medicamento(int idmedicamento, String nome, String principio_ativo, double valor, int quantidade, String validade) {
        this.idmedicamento = idmedicamento;
        this.nome = nome;
        this.principio_ativo = principio_ativo;
        this.valor = valor;
        this.quantidade = quantidade;
        this.validade = validade;
    }
    
    public Medicamento( ) {
      
    }

    public String getValidade() {
        return validade;
    }

    public int getIdmedicamento() {
        return idmedicamento;
    }

    public String getNome() {
        return nome;
    }

    public String getPrincipio_ativo() {
        return principio_ativo;
    }

    public double getValor() {
        return valor;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setIdmedicamento(int idmedicamento) {
        this.idmedicamento = idmedicamento;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPrincipio_ativo(String principio_ativo) {
        this.principio_ativo = principio_ativo;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public void setValidade(String validade) {
        this.validade = validade;
    } 
}
