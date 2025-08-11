package com.TATA._STRIVE.TAKIP.Controller;

import com.TATA._STRIVE.TAKIP.Entity.Project;
import com.TATA._STRIVE.TAKIP.Service.ProjectService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/projects")
public class ProjectController {

    private final ProjectService service;

    public ProjectController(ProjectService service) {
        this.service = service;
    }

    @GetMapping
    public List<Project> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Project getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    @PostMapping
    public Project create(@RequestBody Project p) {
        return service.save(p);
    }

    @PutMapping("/{id}")
    public Project update(@PathVariable Integer id, @RequestBody Project p) {
        p.setProjectId(id);
        return service.save(p);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}



