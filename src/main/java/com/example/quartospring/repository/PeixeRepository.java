package com.example.quartospring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.quartospring.entity.Peixe;
import java.util.List;


public interface PeixeRepository extends JpaRepository<Peixe, Long> {
    List<Peixe> findByNome(String nome);
}
