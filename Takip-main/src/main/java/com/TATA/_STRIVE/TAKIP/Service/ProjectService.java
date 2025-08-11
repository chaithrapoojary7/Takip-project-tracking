package com.TATA._STRIVE.TAKIP.Service;

import com.TATA._STRIVE.TAKIP.Entity.Project;
import com.TATA._STRIVE.TAKIP.Repository.ProjectRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ProjectService {

    private final ProjectRepository repo;

    public ProjectService(ProjectRepository repo) {
        this.repo = repo;
    }

    public List<Project> getAll() {
        return repo.findAll();
    }
    public Project getById(Integer id) {
        return repo.findById(id).orElse(null);
    }
    public Project save(Project p) {
        return repo.save(p);
    }
    public void delete(Integer id) {
        repo.deleteById(id);
    }
}

