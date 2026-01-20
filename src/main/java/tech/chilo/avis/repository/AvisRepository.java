package tech.chilo.avis.repository;

import org.springframework.data.repository.CrudRepository;
import tech.chilo.avis.entite.Avis;

public interface AvisRepository extends CrudRepository<Avis, Integer> {

}
