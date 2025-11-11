package org.example.vagasonlinebe.restcontrollers;

import org.example.vagasonlinebe.services.EmpresasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin("*")
@RequestMapping(value = "apis/empresas")
public class EmpresasController {

    @Autowired
    EmpresasService empresasService;
    @GetMapping
    public ResponseEntity<Object> getAll(){
        return ResponseEntity.ok(empresasService.getAll());
    }
}
