package com.eduardo.categorias.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eduardo.categorias.entities.Categoria;



@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long>{

}
