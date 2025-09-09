package br.edu.ifsp.arqdsw3.livrariaVirtual.repository;

import br.edu.ifsp.arqdsw3.livrariaVirtual.model.Livro;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class LivroRepository {
    private final List<Livro> livros = new ArrayList<>(List.of(new Livro("Dom Casmurro", "machadão", 1899, 3)));

    public void salvar(Livro livro){
        livros.add(livro);
    }

    public List<Livro> listar(){
        return livros;
    }
}
