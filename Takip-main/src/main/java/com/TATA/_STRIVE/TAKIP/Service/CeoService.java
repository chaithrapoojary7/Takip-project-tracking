package com.TATA._STRIVE.TAKIP.Service;

import com.TATA._STRIVE.TAKIP.Entity.Ceo;
import com.TATA._STRIVE.TAKIP.Repository.CeoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CeoService {

        private final CeoRepository repo;

        public CeoService(CeoRepository repo) {
            this.repo = repo;
        }
        public List<Ceo> getAll() {
            return repo.findAll();
        }
        public Ceo getById(Integer id) {
            return repo.findById(id).orElse(null);
        }
        public Ceo save(Ceo c) {
            return repo.save(c);
        }
        public void delete(Integer id) {
            repo.deleteById(id);
        }
    }

