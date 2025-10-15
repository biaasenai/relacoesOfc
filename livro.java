package atividade2;

public class livro {
	
	  private String titulo;
	    private autor autor; 

	    public livro(String titulo, String nomeAutor) {
	        this.titulo = titulo;
	        this.autor = new autor(nomeAutor);
	    }

	    public String getTitulo() {
	        return titulo;
	    }

	    public void setTitulo(String titulo) {
	        this.titulo = titulo;
	    }

	    public String getAutor() {
	        return autor.getNome();
	    }
	}


