package orientação;

public class biblioteca {
	public void emprestarLivro(livro Livro , usuario ususario ) {
		Emprestimo emprestimo = new Emprestimo(Livro,ususario); 
		emprestimo.realizarEmprestimo();
		
		
		
	}
	
}
