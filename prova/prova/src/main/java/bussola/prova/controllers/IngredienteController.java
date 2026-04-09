package bussola.prova.controllers;


import bussola.prova.models.IngredienteModel;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import bussola.prova.services.IngredienteService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/ingrediente")
@CrossOrigin("*")
public class IngredienteController {
    private final IngredienteService ingredienteService;

    @PostMapping
    public IngredienteModel save(@RequestBody IngredienteModel ingredienteModel) {
        return ingredienteService.save(ingredienteModel);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        ingredienteService.deleteById(id);
    }
}
