package com.kader.produits.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kader.produits.entities.Produit;

public interface ProduitRepository extends JpaRepository<Produit, Long> {

}
