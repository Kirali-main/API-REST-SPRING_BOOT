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
import com.example.demo.models.DocenteModel;
import com.example.demo.models.response.ResponseModel;
import com.example.demo.services.DocenteService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/docente")
@Tag(name = "Docentes", description = "API para la gestión de Docentes")
public class DocenteController {
	
	@Autowired
	private DocenteService docenteService;
	
	@Operation(summary = "Obtener todos los docentes", description = "Retorna una lista con todos los docentes registrados")
	@ApiResponses(value = {
		@ApiResponse(responseCode = "200", description = "Lista obtenida exitosamente",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = DocenteModel.class)))
	})
	@GetMapping
	public ResponseEntity<List<DocenteModel>> getAll(){
		return ResponseEntity.ok(docenteService.getAll());
	}
	
	@Operation(summary = "Registrar un nuevo docente", description = "Crea un nuevo registro de docente en la base de datos")
	@ApiResponses(value = {
		@ApiResponse(responseCode = "201", description = "Docente creado exitosamente",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = DocenteModel.class))),
		@ApiResponse(responseCode = "400", description = "Datos inválidos",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
	})
	@PostMapping
	public ResponseEntity<DocenteModel> save(
			@Parameter(description = "Objeto docente a registrar", required = true)
			@RequestBody DocenteModel docenteModel) {
		return ResponseEntity.status(HttpStatus.CREATED).body(docenteService.save(docenteModel));
	}
	
	@Operation(summary = "Actualizar un docente", description = "Actualiza los datos de un docente existente")
	@ApiResponses(value = {
		@ApiResponse(responseCode = "200", description = "Docente actualizado exitosamente",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = DocenteModel.class))),
		@ApiResponse(responseCode = "404", description = "Docente no encontrado",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
		@ApiResponse(responseCode = "400", description = "Datos inválidos",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
	})
	@PutMapping
	public ResponseEntity<DocenteModel> update(
			@Parameter(description = "Objeto docente con datos actualizados (debe incluir ID)", required = true)
			@RequestBody DocenteModel docenteModel) {
		return ResponseEntity.ok(docenteService.update(docenteModel));
	}
	
	@Operation(summary = "Eliminar un docente", description = "Elimina un docente por su ID")
	@ApiResponses(value = {
		@ApiResponse(responseCode = "200", description = "Docente eliminado exitosamente",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseModel.class))),
		@ApiResponse(responseCode = "404", description = "Docente no encontrado",
				content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
	})
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseModel> delete(
			@Parameter(description = "ID del docente a eliminar", required = true)
			@PathVariable("id") Long id){
		return ResponseEntity.ok(docenteService.delete(id));
	}
}