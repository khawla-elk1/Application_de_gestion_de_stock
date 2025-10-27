package ma.projet.service;



import ma.projet.classes.Commande;
import ma.projet.dao.CommandeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CommandeService {

    @Autowired
    private CommandeRepository commandeRepository;

    public Commande create(Commande c) {
        return commandeRepository.save(c);
    }

    public List<Commande> findAll() {
        return commandeRepository.findAll();
    }

    public Optional<Commande> findById(int id) {
        return commandeRepository.findById(id);
    }

    public Commande update(Commande c) {
        return commandeRepository.save(c);
    }

    public void delete(Commande c) {
        commandeRepository.delete(c);
    }
}