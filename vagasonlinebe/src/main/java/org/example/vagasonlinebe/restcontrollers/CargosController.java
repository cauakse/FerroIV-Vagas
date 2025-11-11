package org.example.vagasonlinebe.restcontrollers;

import org.example.vagasonlinebe.repositories.Repository;
import org.example.vagasonlinebe.services.CargosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin("*")
@RequestMapping(value = "apis/cargos")
public class CargosController {

    @Autowired
    CargosService cargosService;

    @GetMapping
    public ResponseEntity<Object> getCargos() {
       return ResponseEntity.ok(cargosService.getAll());
    }
}
