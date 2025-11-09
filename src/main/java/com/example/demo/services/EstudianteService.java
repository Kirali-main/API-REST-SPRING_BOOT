package com.example.demo.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.exceptions.BadRequestException;
import com.example.demo.exceptions.ResourceNotFoundException;
import com.example.demo.models.EstudianteModel;
import com.example.demo.models.response.ResponseModel;
import com.example.demo.repositories.EstudianteRepository;

@Service
public class EstudianteService {
	
	@Autowired
	EstudianteRepository estudianteRepository; 
	
	public List<EstudianteModel> getAll(){
		return (List<EstudianteModel>) estudianteRepository.findAll();
	}
	
	public EstudianteModel save(EstudianteModel estudiante) {
		// Validaciones
		validarEstudiante(estudiante);
		
		// Asegurar que el ID sea null para nuevos registros
		estudiante.setId(null);
		return estudianteRepository.save(estudiante);
	}
	
	public EstudianteModel update(EstudianteModel estudiante) {
		// Validar que el ID no sea nulo
		if (estudiante.getId() == null) {
			throw new BadRequestException("El ID es requerido para actualizar un estudiante");
		}
		
		// Verificar que existe
		if (!estudianteRepository.existsById(estudiante.getId())) {
			throw new ResourceNotFoundException("El estudiante con ID " + estudiante.getId() + " no existe");
		}
		
		// Validaciones
		validarEstudiante(estudiante);
		
		return estudianteRepository.save(estudiante);
	}
	
	public ResponseModel delete(Long id) {
		if (!estudianteRepository.existsById(id)) {
			throw new ResourceNotFoundException("El estudiante con ID " + id + " no existe");
		}
		
		estudianteRepository.deleteById(id);
		return new ResponseModel(true, "Estudiante eliminado exitosamente");
	}
	
	private void validarEstudiante(EstudianteModel estudiante) {
		if (estudiante.getCodigo() == null || estudiante.getCodigo().trim().isEmpty()) {
			throw new BadRequestException("El código del estudiante es obligatorio");
		}
		if (estudiante.getNombres() == null || estudiante.getNombres().trim().isEmpty()) {
			throw new BadRequestException("Los nombres del estudiante son obligatorios");
		}
		if (estudiante.getApellidos() == null || estudiante.getApellidos().trim().isEmpty()) {
			throw new BadRequestException("Los apellidos del estudiante son obligatorios");
		}
		if (estudiante.getFechaNacimiento() == null) {
			throw new BadRequestException("La fecha de nacimiento es obligatoria");
		}
		if (estudiante.getNumeroDocumento() == null || estudiante.getNumeroDocumento().trim().isEmpty()) {
			throw new BadRequestException("El número de documento es obligatorio");
		}
		if (estudiante.getGrupoSanguineo() == null || estudiante.getGrupoSanguineo().trim().isEmpty()) {
			throw new BadRequestException("El grupo sanguíneo es obligatorio");
		}
	}
}
