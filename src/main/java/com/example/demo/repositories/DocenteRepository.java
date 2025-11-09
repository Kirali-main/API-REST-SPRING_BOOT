package com.example.demo.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.DocenteModel;


@Repository
public interface DocenteRepository extends CrudRepository<DocenteModel, Long> {
    boolean existsByCedula(String cedula);
    boolean existsByCodigo(String codigo);
    boolean existsByCorreoInstitucional(String correoInstitucional);
    DocenteModel findByCedula(String cedula);
    DocenteModel findByCodigo(String codigo);
    DocenteModel findByCorreoInstitucional(String correoInstitucional);
}