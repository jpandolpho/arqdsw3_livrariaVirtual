package br.edu.ifsp.arqdsw3.livrariaVirtual.service;

import br.edu.ifsp.arqdsw3.livrariaVirtual.model.Livro;
import br.edu.ifsp.arqdsw3.livrariaVirtual.repository.LivroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {
    private final LivroRepository repository;

    public LivroService(LivroRepository repository){
        this.repository = repository;
    }

    public void adicionar(Livro livro){
        repository.salvar(livro);
    }

    public List<Livro> listar(){
        return repository.listar();
    }
}
