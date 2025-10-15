package atividade1;

public class empresa {
	
	private String nome;
    private departamento departamento; 

    public empresa(String nome, departamento departamento) {
        this.nome = nome;
        this.departamento = departamento;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public departamento getDepartamento() {
        return departamento;
    }
}


