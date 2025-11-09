package com.example.demo.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.exceptions.BadRequestException;
import com.example.demo.exceptions.ResourceNotFoundException;
import com.example.demo.models.DocenteModel;
import com.example.demo.models.response.ResponseModel;
import com.example.demo.repositories.DocenteRepository;

@Service
public class DocenteService {
	
	@Autowired
	DocenteRepository docenteRepository;
	
	public List<DocenteModel> getAll() {
		return (List<DocenteModel>) docenteRepository.findAll();
	}
	
	public DocenteModel save(DocenteModel docente) {
		// Validaciones
		validarDocente(docente);
		
		// Verificar duplicado de cédula
		if (docenteRepository.existsByCedula(docente.getCedula())) {
			throw new BadRequestException("Ya existe un docente con la cédula: " + docente.getCedula());
		}
		
		// Verificar duplicado de código
		if (docenteRepository.existsByCodigo(docente.getCodigo())) {
			throw new BadRequestException("Ya existe un docente con el código: " + docente.getCodigo());
		}
		
		// Verificar duplicado de correo institucional
		if (docenteRepository.existsByCorreoInstitucional(docente.getCorreoInstitucional())) {
			throw new BadRequestException("Ya existe un docente con el correo institucional: " + docente.getCorreoInstitucional());
		}
		
		// Asegurar que el ID sea null para nuevos registros
		docente.setId(null);
		return docenteRepository.save(docente);
	}
	
	public DocenteModel update(DocenteModel docente) {
		// Validar que el ID no sea nulo
		if (docente.getId() == null) {
			throw new BadRequestException("El ID es requerido para actualizar un docente");
		}
		
		// Verificar que existe
		if (!docenteRepository.existsById(docente.getId())) {
			throw new ResourceNotFoundException("El docente con ID " + docente.getId() + " no existe");
		}
		
		// Validaciones
		validarDocente(docente);
		
		return docenteRepository.save(docente);
	}
	
	public ResponseModel delete(Long id) {
		if (!docenteRepository.existsById(id)) {
			throw new ResourceNotFoundException("El docente con ID " + id + " no existe");
		}
		
		docenteRepository.deleteById(id);
		return new ResponseModel(true, "Docente eliminado exitosamente");
	}
	
	private void validarDocente(DocenteModel docente) {
		if (docente.getCodigo() == null || docente.getCodigo().trim().isEmpty()) {
			throw new BadRequestException("El código del docente es obligatorio");
		}
		if (docente.getCedula() == null || docente.getCedula().trim().isEmpty()) {
			throw new BadRequestException("La cédula del docente es obligatoria");
		}
		if (docente.getNombreCompleto() == null || docente.getNombreCompleto().trim().isEmpty()) {
			throw new BadRequestException("El nombre completo del docente es obligatorio");
		}
		if (docente.getCorreoInstitucional() == null || docente.getCorreoInstitucional().trim().isEmpty()) {
			throw new BadRequestException("El correo institucional es obligatorio");
		}
		if (!docente.getCorreoInstitucional().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
			throw new BadRequestException("El correo institucional no tiene un formato válido");
		}
		if (docente.getAreaConocimiento() == null || docente.getAreaConocimiento().trim().isEmpty()) {
			throw new BadRequestException("El área de conocimiento es obligatoria");
		}
	}
}
