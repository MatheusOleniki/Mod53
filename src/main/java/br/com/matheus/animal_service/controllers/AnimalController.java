package br.com.matheus.animal_service.controllers;

import br.com.matheus.animal_service.entidades.Animal;
import br.com.matheus.animal_service.repositorios.AnimalRepository;
import org.springframework.web.bind.annotation.*;

import java.sql.Date;
import java.util.List;

@RestController
@RequestMapping("/animais")
public class AnimalController {
    private AnimalRepository repository;

    public AnimalController(AnimalRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    private List<Animal> findAll() {
        return repository.findAll();
    }

    @PostMapping
    private Animal create(@RequestBody  Animal animal) {
        return repository.save(animal);
    }

    @GetMapping("/not-adopted")
    private List<Animal> findNotAdopted() {
        return repository.findNotAdopted();
    }

    @GetMapping("/adopted")
    private List<Animal> findAdopted() {
        return repository.findAdopted();
    }

    @GetMapping("/resgates")
    public List<Object[]> resgatesPorFuncionario(
            @RequestParam Date inicio,
            @RequestParam Date fim
    ) {
        return repository.countResgatesPorFuncionario(inicio, fim);
    }
}
