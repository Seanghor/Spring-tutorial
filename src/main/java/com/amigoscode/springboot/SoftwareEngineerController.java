package com.amigoscode.springboot;
import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/software-engineerings")
public class SoftwareEngineerController {

    private final SoftwareEngineerService softwareEngineerService;

    public SoftwareEngineerController(SoftwareEngineerService softwareEngineerService){
        this.softwareEngineerService =  softwareEngineerService;
    }

    @GetMapping
    public List<SoftwareEngineer> getEngineers(){
        return softwareEngineerService.getSoftwareEngineer();
//        return List.of(
//                new SoftwareEngineer(
//                1, "Seanghor", "Js, Java, React, Vue"
//                ),
//                new SoftwareEngineer(
//                        2, "Flick", "Flutter, C#, React, Vue"
//                ),
//                new SoftwareEngineer(
//                        3, "Dudu", "Go, Java, Angular, Tailwind"
//                )
//        );
    };

    // Create
    @PostMapping("/insert")
    public void addSoftwareEngineer(@RequestBody SoftwareEngineer softwareEngineer){
        softwareEngineerService.insertSoftwareEngineer(softwareEngineer);
    }


    // Get by ID
    @GetMapping("{id}")
    public SoftwareEngineer getSoftwareEngineerByID(@PathVariable Integer id){
        return softwareEngineerService.findSoftwareEngineerById(id);
    }

    // Update
    @PutMapping("{id}")
    public void updateSoftwareEngineer(
            @PathVariable Integer id,
            @RequestBody SoftwareEngineer softwareEngineer
    ){
        softwareEngineerService.updateSoftwareEngineer(id, softwareEngineer);
    }

    // Delete
    @DeleteMapping("{id}")
    public void deleteSoftwareEngineer(@PathVariable Integer id){
        softwareEngineerService.deleteSoftwareEngineer(id);
    }
}
