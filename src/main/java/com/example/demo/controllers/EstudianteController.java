package com.example.demo.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.exceptions.ErrorResponse;
import com.example.demo.models.EstudianteModel;
import com.example.demo.models.response.ResponseModel;
import com.example.demo.services.EstudianteService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/estudiante")
@Tag(name = "Estudiantes", description = "API para la gestión de Estudiantes")
public class EstudianteController {
	
	@Autowired
	private EstudianteService estudianteService;
	
	@Operation(summary = "Obtener todos los estudiantes", description = "Retorna una lista con todos los estudiantes registrados")
	@ApiResponses(value = {
		@ApiResponse(responseCode = "200", description = "Lista obtenida exitosamente",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = EstudianteModel.class)))
	})
	@GetMapping
	public ResponseEntity<List<EstudianteModel>> getAll(){
		return ResponseEntity.ok(estudianteService.getAll());
	}
	
	@Operation(summary = "Registrar un nuevo estudiante", description = "Crea un nuevo registro de estudiante en la base de datos")
	@ApiResponses(value = {
		@ApiResponse(responseCode = "201", description = "Estudiante creado exitosamente",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = EstudianteModel.class))),
		@ApiResponse(responseCode = "400", description = "Datos inválidos",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
	})
	@PostMapping
	public ResponseEntity<EstudianteModel> save(
			@Parameter(description = "Objeto estudiante a registrar", required = true)
			@RequestBody EstudianteModel estudianteModel) {
		return ResponseEntity.status(HttpStatus.CREATED).body(estudianteService.save(estudianteModel));
	}
	
	@Operation(summary = "Actualizar un estudiante", description = "Actualiza los datos de un estudiante existente")
	@ApiResponses(value = {
		@ApiResponse(responseCode = "200", description = "Estudiante actualizado exitosamente",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = EstudianteModel.class))),
		@ApiResponse(responseCode = "404", description = "Estudiante no encontrado",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
		@ApiResponse(responseCode = "400", description = "Datos inválidos",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
	})
	@PutMapping
	public ResponseEntity<EstudianteModel> update(
			@Parameter(description = "Objeto estudiante con datos actualizados (debe incluir ID)", required = true)
			@RequestBody EstudianteModel estudianteModel) {
		return ResponseEntity.ok(estudianteService.update(estudianteModel));
	}
	
	@Operation(summary = "Eliminar un estudiante", description = "Elimina un estudiante por su ID")
	@ApiResponses(value = {
		@ApiResponse(responseCode = "200", description = "Estudiante eliminado exitosamente",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseModel.class))),
		@ApiResponse(responseCode = "404", description = "Estudiante no encontrado",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
	})
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseModel> delete(
			@Parameter(description = "ID del estudiante a eliminar", required = true)
			@PathVariable("id") Long id){
		return ResponseEntity.ok(estudianteService.delete(id));
	}
}