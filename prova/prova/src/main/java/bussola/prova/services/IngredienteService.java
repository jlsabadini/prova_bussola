package bussola.prova.services;


import bussola.prova.models.IngredienteModel;
import bussola.prova.repositories.IngredienteRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class IngredienteService {
    public final IngredienteRepository ingredienteRepository;

    public IngredienteModel save(IngredienteModel ingredienteModel) {
        return ingredienteRepository.save(ingredienteModel);
    } //POST


    public void deleteById(Long id){
        ingredienteRepository.deleteById(id);
    } //DELETE
}