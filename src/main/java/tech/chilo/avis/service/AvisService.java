package tech.chilo.avis.service;

import org.springframework.stereotype.Service;
import tech.chilo.avis.entite.Avis;
import tech.chilo.avis.repository.AvisRepository;

import java.util.List;

@Service
public class AvisService {

    private final AvisRepository avisRepository;

    public AvisService(AvisRepository avisRepository) {
        this.avisRepository = avisRepository;
    }

    public void creer(Avis avis){
        this.avisRepository.save(avis);
    }

    public List<Avis> liste() {
        return (List<Avis>) this.avisRepository.findAll();
    }
}
