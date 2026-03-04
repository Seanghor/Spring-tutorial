package com.amigoscode.springboot;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class SoftwareEngineerService {

    private final SoftwareEngineerRepository softwareEngineerRepository;

    public SoftwareEngineerService(SoftwareEngineerRepository softwareEngineerRepository) {
        this.softwareEngineerRepository = softwareEngineerRepository;
    }

    // ✅ Get all
    public List<SoftwareEngineer> getSoftwareEngineer(){
        return softwareEngineerRepository.findAll();
    }

    // ✅ Insert with validation
    public void insertSoftwareEngineer(SoftwareEngineer softwareEngineer){

        String name = softwareEngineer.getName();

        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("Name cannot be empty");
        }

        System.out.println("New Software Engineer: " + name);

        softwareEngineerRepository.save(softwareEngineer);
    }

    // ✅ Get by ID
    public SoftwareEngineer findSoftwareEngineerById(Integer id){
        return softwareEngineerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Software Engineer not found"));
    }

    // ✅ Update
    public void updateSoftwareEngineer(Integer id, SoftwareEngineer updatedData){

        SoftwareEngineer existing = findSoftwareEngineerById(id);

        if(updatedData.getName() != null && !updatedData.getName().isBlank()){
            existing.setName(updatedData.getName());
        }

        if(updatedData.getTechStack() != null){
            existing.setTechStack(updatedData.getTechStack());
        }

        softwareEngineerRepository.save(existing);
    }

    // ✅ Delete
    public void deleteSoftwareEngineer(Integer id){

        if(!softwareEngineerRepository.existsById(id)){
            throw new IllegalArgumentException("Software Engineer not found");
        }

        softwareEngineerRepository.deleteById(id);
    }

    // ✅ Custom logic example (check duplicate name)
    public void insertWithCheck(SoftwareEngineer softwareEngineer){

        String name = softwareEngineer.getName();

        boolean exists = softwareEngineerRepository
                .findAll()
                .stream()
                .anyMatch(se -> se.getName().equalsIgnoreCase(name));

        if(exists){
            throw new IllegalArgumentException("Name already exists");
        }

        softwareEngineerRepository.save(softwareEngineer);
    }
}