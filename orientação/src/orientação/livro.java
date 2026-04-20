package orientação;

public class livro {
     private String titulo;
     private String autor;
     private boolean disponivel;
     
	 public livro(String titulo, String autor) {	
		this.titulo = titulo;
		this.autor = autor;
		this.disponivel = true;
	 }
      public void emprestar() {
    	  this.disponivel = false; 	  
      }
	  public boolean getDisponivel() {
		  return this.disponivel;
	  }
	  public void setDisponivel(boolean disponivel) {
		  this.disponivel = disponivel;
	  }
	  public String getTitulo() {
		  return titulo;
	  }
	  public void setTitulo(String titulo) {
		  this.titulo = titulo;
	  }
	  public String getAutor() {
		  return autor;
	  }
	  public void setAutor(String autor) {
		  this.autor = autor;
	  }
      
		
	
}
