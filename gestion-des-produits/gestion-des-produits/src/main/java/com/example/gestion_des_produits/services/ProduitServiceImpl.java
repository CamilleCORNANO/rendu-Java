package com.example.gestion_des_produits.services;

import com.example.gestion_des_produits.model.Produit;
import com.example.gestion_des_produits.model.ProduitRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProduitServiceImpl implements ProduitService {

    private final ProduitRepository repo;

    public ProduitServiceImpl(ProduitRepository repo) {
        this.repo = repo;
    }

    @Override
    public Page<Produit> search(String q, String type, Pageable pageable) {
        return null;
    }

    @Override
    public List<Produit> findAll() {
        return repo.findAll();
    }

    @Override
    public Produit save(Produit produit) {
        return repo.save(produit);
    }

    @Override
    public Produit getById(Long id) {
        return repo.findById(Math.toIntExact(id))
                .orElseThrow(() -> new RuntimeException("Produit introuvable"));
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(Math.toIntExact(id));
    }
}
