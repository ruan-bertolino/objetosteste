package orientação;

public class Emprestimo {
	private livro livro;
	private usuario ususario;
	
	public Emprestimo(livro livro, usuario ususario) {
		super();
		this.livro = livro;
		this.ususario = ususario;
	}
	public void realizarEmprestimo() {
		if (this.livro.getDisponivel() ) {
			this.livro.emprestar();
			System.out.println(ususario.getNome() + " pegou o livro " +
			     livro.getTitulo());
		}else {
			System.out.println("Livro indisponivel");
	}
}
}