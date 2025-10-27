package ma.projet.service;


import ma.projet.classes.Categorie;
import ma.projet.dao.CategorieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategorieService {

    @Autowired
    private CategorieRepository categorieRepository;

    public Categorie create(Categorie c) {
        return categorieRepository.save(c);
    }

    public List<Categorie> findAll() {
        return categorieRepository.findAll();
    }

    public Optional<Categorie> findById(int id) {
        return categorieRepository.findById(id);
    }

    public Categorie update(Categorie c) {
        return categorieRepository.save(c); // save() gère l'update si l'ID existe
    }

    public void delete(Categorie c) {
        categorieRepository.delete(c);
    }
}