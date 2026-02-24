package com.petbackend.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.petbackend.entity.Dog;
import com.petbackend.repository.DogRepository;

@RestController
@RequestMapping("/api/dogs")
@CrossOrigin(origins = "*")
public class DogController {

    @Autowired
    private DogRepository dogRepo;

    @GetMapping
    public List<Dog> getAllDogs() {
        return dogRepo.findAll();
    }

    @PostMapping("/upload")
    public Dog uploadDog(
            @RequestParam String name,
            @RequestParam String breed,
            @RequestParam int age,
            @RequestParam MultipartFile file
    ) throws IOException {

        String uploadDir = "uploads/";
        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdir();

        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        Files.write(Paths.get(uploadDir + fileName), file.getBytes());

        Dog dog = new Dog();
        dog.setName(name);
        dog.setBreed(breed);
        dog.setAge(age);
        dog.setImageName(fileName);

        return dogRepo.save(dog);
    }
    @PostMapping("/adopt/{id}")
    public Dog adoptDog(@PathVariable Long id) {

        Dog dog = dogRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Dog not found"));

        dog.setAdopted(true);

        return dogRepo.save(dog);
    }
}
