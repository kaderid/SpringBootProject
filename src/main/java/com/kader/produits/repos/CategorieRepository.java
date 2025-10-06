package com.kader.produits.repos;
import org.springframework.data.jpa.repository.JpaRepository;
import com.kader.produits.entities.Categorie;

@RepositoryRestResource(path = "cat")
@CrossOrigin("http://localhost:4200/") //pour autoriser angular
public interface CategorieRepository extends JPARepository<Categorie, Long> {
}
