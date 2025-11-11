package org.example.vagasonlinebe.restcontrollers;

import org.example.vagasonlinebe.entities.Vaga;
import org.example.vagasonlinebe.services.VagasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "apis/vagas")
@CrossOrigin("*")
public class vagasonlineRestController {

    @Autowired
    VagasService vagasService;

    @GetMapping
    public ResponseEntity<Object> getAllVagas(){
        return ResponseEntity.ok(vagasService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getById(@PathVariable("id") String id){
        return ResponseEntity.ok(vagasService.getById(id));
    }

    @PutMapping
    public ResponseEntity<Object> alterarVaga(@RequestBody Vaga vaga){
        return ResponseEntity.ok(vagasService.alterarVaga(vaga));
    }

    @PostMapping
    public ResponseEntity<Object> criarVaga(@RequestBody Vaga vaga){
        return ResponseEntity.status(201).body(vagasService.criarVaga(vaga));
    }

    @DeleteMapping("/{registro}")
    public ResponseEntity<Object> deletarVaga(@PathVariable("registro") String registro){
        return ResponseEntity.status(204).body(vagasService.deletarVaga(registro));
    }

}
