package com.idk.hobby.services;

import com.idk.hobby.converters.ThoughDTOConverter;
import com.idk.hobby.enums.StateOfProgress;
import com.idk.hobby.exceptions.ThoughtDateException;
import com.idk.hobby.exceptions.ThoughtNotFoundException;
import com.idk.hobby.interfaces.ThoughtMethods;
import com.idk.hobby.models.ThoughtDTO;
import com.idk.hobby.repositories.ThoughtRepository;
import lombok.AllArgsConstructor;
import com.idk.hobby.models.Thoughts;
import org.springframework.stereotype.Service;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class ThoughtService implements ThoughtMethods {
    private ThoughtRepository thoughtRepository;
    private  ThoughDTOConverter thoughDTOConverter;

    @Override
    public ThoughtDTO getThoughtById(Long id) {
        var thought = findThoughtById(id);
        return thoughDTOConverter.thoughtTODTO(thought);
    }

    @Override
    public List<ThoughtDTO> getAllThoughts() {
        return thoughtRepository.findAll().stream()
                .peek(this::checkStateOfProgressValidity)
                .map(thoughDTOConverter::thoughtTODTO).toList();
    }

    @Override
    public ThoughtDTO postThought(ThoughtDTO thoughtDTO) {
        saveThought(thoughDTOConverter.DTOToThought(thoughtDTO));
        return thoughtDTO;
    }

    @Override
    public ThoughtDTO editThought(Long id, ThoughtDTO thoughtDTO) {
        var thoughtToEdit = findThoughtById(id);
        if (thoughtDTO.getDateDue().isBefore(LocalDate.now())){
            throw new ThoughtDateException("The due date cannot be in the past.");
        }
        thoughtToEdit.setDateDue(thoughtDTO.getDateDue());
        thoughtToEdit.setName(thoughtDTO.getName());
        thoughtToEdit.setDescription(thoughtDTO.getDescription());
        thoughtToEdit.setStateOfProgress(thoughtDTO.getStateOfProgress());
        thoughtRepository.save(thoughtToEdit);
        return thoughtDTO;
    }

    @Override
    public String deleteThoughtById(Long id) {
        thoughtRepository.deleteById(id);
        return ("Thought with the id of " + id + " was deleted");
    }

    private Thoughts findThoughtById(Long id){
        return thoughtRepository.findById(id).orElseThrow(()-> new ThoughtNotFoundException("The thought was not found"));
    }

    private void saveThought (Thoughts thoughts){
        checkDateValidity(thoughts);
        thoughts.setStateOfProgress(StateOfProgress.IN_PROGRESS);
        thoughts.setDateOfCreation(LocalDate.now());
        thoughtRepository.save(thoughts);
    }
    private void checkDateValidity(Thoughts thoughts){
         if (thoughts.getDateOfCreation() == null){
            thoughts.setDateOfCreation(LocalDate.now());
        }
        else if (thoughts.getDateOfCreation().isBefore(LocalDate.now()) || thoughts.getDateDue().isBefore(LocalDate.now())){
            throw new ThoughtDateException("The date cannot be in the past.");
        }else if (thoughts.getDateDue().isBefore(thoughts.getDateOfCreation())){
            throw new ThoughtDateException("The end date cannot be in the past");
        }
    }

    private void checkStateOfProgressValidity(Thoughts thought){
        if (thought.getDateDue().isBefore(LocalDate.now())){
            thought.setStateOfProgress(StateOfProgress.EXPIRED);
            thoughtRepository.save(thought);
        }

    }
}
