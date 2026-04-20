package orientação;

public class mainjava {
	public static void main (String[] args) {
		livro livro1 = new livro(" Java Basico ","Autor Ruan ");
 		livro livro2 = new livro("Poo","Autor Leandro");
		
		usuario ususario1 = new usuario("Miguel");
		usuario ususario2 = new usuario("Arthur");
		
		biblioteca Biblioteca = new biblioteca();
		
		Biblioteca.emprestarLivro(livro1 , ususario1);
		Biblioteca.emprestarLivro(livro2 , ususario2);
}
}