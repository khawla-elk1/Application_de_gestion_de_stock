package ma.projet.service;

import ma.projet.classes.LigneCommandeProduit;
import ma.projet.dao.LigneCommandeProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LigneCommandeService {

    @Autowired
    private LigneCommandeProduitRepository lcpRepository;

    public LigneCommandeProduit create(LigneCommandeProduit l) {
        return lcpRepository.save(l);
    }

    public List<LigneCommandeProduit> findAll() {
        return lcpRepository.findAll();
    }

    public Optional<LigneCommandeProduit> findById(int id) {
        return lcpRepository.findById(id);
    }

    public LigneCommandeProduit update(LigneCommandeProduit l) {
        return lcpRepository.save(l);
    }

    public void delete(LigneCommandeProduit l) {
        lcpRepository.delete(l);
    }
}