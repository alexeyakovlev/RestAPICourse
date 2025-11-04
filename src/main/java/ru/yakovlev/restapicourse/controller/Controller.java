package ru.yakovlev.restapicourse.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.yakovlev.restapicourse.kafka.KafkaProducer;
import ru.yakovlev.restapicourse.repository.CatRepository;

@RestController
public class Controller {

    private final KafkaProducer kafkaProducer;

    private final CatRepository catRepository;

    public Controller(KafkaProducer kafkaProducer, CatRepository catRepository) {
        this.kafkaProducer = kafkaProducer;
        this.catRepository = catRepository;
    }

    @PostMapping("/kafka/send")
    public String send(@RequestParam int id) {

        var cat = catRepository.findById(id).orElseThrow();
        kafkaProducer.sendMessage(cat.toString());

        return "Success";
    }

}
