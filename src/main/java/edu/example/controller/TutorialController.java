package edu.example.controller;

import edu.example.entity.Tutorial;
import edu.example.exception.TutorialNotFoundException;
import edu.example.service.TutorialService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api")
@AllArgsConstructor
public class TutorialController {
    private final TutorialService ts;

    @PostMapping
    public ResponseEntity<Tutorial> createTutorial(@RequestBody Tutorial tutorial){
        return new ResponseEntity<>(ts.addTutorial(tutorial), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Tutorial>> getAllFromDb(){
        return ResponseEntity.ok(ts.getAllTutorial());
    }

    @GetMapping("{id}")
    public ResponseEntity<Tutorial> getAFromDb(@PathVariable Long id){
        Tutorial fetch=ts.getTutorialById(id).orElseThrow(()->new TutorialNotFoundException("not found "+id));
        return ResponseEntity.ok(fetch);
    }

    @PutMapping("{id}")
    public ResponseEntity<Tutorial>updateAtutorial(@PathVariable Long id,@RequestBody Tutorial tutorial){
        return ResponseEntity.ok(ts.updateTutorial(id,tutorial));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteATutorial(@PathVariable Long id){
        return ResponseEntity.ok(ts.deleteTutorial(id));
    }
}
