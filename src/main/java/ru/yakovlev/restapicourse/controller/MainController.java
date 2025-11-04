package ru.yakovlev.restapicourse.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import ru.yakovlev.restapicourse.DTO.CatDTO;
import ru.yakovlev.restapicourse.entity.Cat;
import ru.yakovlev.restapicourse.repository.CatRepository;

import java.util.List;

@Tag(name = "Main methods")
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/api")
public class MainController {

    private final CatRepository catRepository;

    @Operation(
            summary = "кладет нового кота в базу",
            description = "Получает DTO кота и билдером собирает и сохраняет кота в базу"
    )
    @PostMapping("/api/add")
    public void addCat(@RequestBody CatDTO catDTO) {
        log.info("New row: " + catRepository.save(Cat.builder()
                .name(catDTO.getName())
                .age(catDTO.getAge())
                .weight(catDTO.getWeight())
                .build())
        );
    }

    @GetMapping("/api/all")
    public List<Cat> getAll() {
        return catRepository.findAll();
    }

    @GetMapping("/api")
    public Cat getCat(@RequestParam int id) {
        return catRepository.findById(id).orElseThrow();
    }

    @DeleteMapping("/api")
    public void deleteCat(@RequestParam int id) {
        catRepository.deleteById(id);
    }


    @PutMapping("/api/add")
    public String changeCat(@RequestBody Cat cat) {
        if (!catRepository.existsById(cat.getId())) {
            return "No such row";
        }
        return catRepository.save(cat).toString();
    }
}