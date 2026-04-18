package edu.example.service.impl;

import edu.example.entity.Tutorial;
import edu.example.exception.TutorialNotFoundException;
import edu.example.repository.TurorialRepository;
import edu.example.service.TutorialService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class TutorialServiceImpl implements TutorialService {
    private final TurorialRepository tr;

    // save a tutorial in DB
    @Override
    public Tutorial addTutorial(Tutorial tutorial) {
        return tr.save(tutorial);
    }

//    // fetch all tutorials from DB
//    @Override
//    public List<Tutorial> getAllTutorial() {
//        return tr.findAll();
//    }

    // fetch all tutorials from DB only not n ull title values
    @Override
    public List<Tutorial> getAllTutorial() {
        return tr.findAll().stream().filter(t->t.getTitle()!=null).toList();
    }

    @Override
    public Optional<Tutorial> getTutorialById(Long id) {

        return tr.findById(id);
    }

    @Override
    public Tutorial updateTutorial(Long id, Tutorial tutorial) {
       Tutorial temp=tr.findById(id).orElseThrow(()->new TutorialNotFoundException("sorry to tutorial by id"+id+"present"));
       temp.setTitle(tutorial.getTitle());
       temp.setDescription(tutorial.getDescription());
       temp.setPublished(tutorial.getPublished());
       return tr.save(temp);
    }

    @Override
    public String deleteTutorial(Long id) {
        Tutorial temp=tr.findById(id).orElseThrow(()->new TutorialNotFoundException("sorry to tutorial by id"+id+"present"));
        tr.deleteById(id);
        return "The turorial with id "+id+" has been deleted from DB";
    }
}
