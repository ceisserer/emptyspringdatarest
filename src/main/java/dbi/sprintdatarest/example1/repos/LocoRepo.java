package dbi.sprintdatarest.example1.repos;

import java.util.List;

import org.springframework.data.repository.ListCrudRepository;

import dbi.sprintdatarest.example1.entities.Locomotive;


// Repository zur Verwaltung der Entitäten, siehe Repository-Pattern: https://simple.wikipedia.org/wiki/Repository_(design_pattern)
// Die ganzen Basis-Methoden (count(), delete, save, findAll) sind im Basis-Interface ListCrudRepository definiert,
// der tatsächliche Code wird automatisch generiert.
// Ein Repository ermöglicht bei SpringDataRest auch Zugriff mittels REST


public interface LocoRepo extends ListCrudRepository<Locomotive, Long> {

   // Query-Methode, JPQL-Query wird anhand des Methoden-Namen automatisch generiert.
   // Erreichbar über REST-URL: http://localhost:8080/locomotives/search/findByModel?model=blurp
   public List<Locomotive> findByModel(String model);
}
