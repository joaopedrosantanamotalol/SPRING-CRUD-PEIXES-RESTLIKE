package com.example.quartospring.service;

import org.springframework.stereotype.Service;

import java.util.List;
import com.example.quartospring.entity.Peixe;
import com.example.quartospring.repository.PeixeRepository;

@Service
public class PeixeService {
    
    private final PeixeRepository repository;

    public PeixeService(PeixeRepository repository) {
        this.repository = repository;
    }

    public List<Peixe> listarPeixes(){
        return repository.findAll();
    }

    public void salvarPeixe(Peixe peixe){
        repository.save(peixe);
    }

    public List<Peixe> buscarPorNome(String nome){
        return repository.findByNome(nome);
    }
     public Peixe buscarPorId(Long id) {
    return repository.findById(id).orElse(null);
}
    public void deletar(Long id){
        repository.deleteById(id);
    }

}
