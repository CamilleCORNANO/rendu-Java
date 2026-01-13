package com.example.gestion_des_produits.controller;

import com.example.gestion_des_produits.model.Produit;
import com.example.gestion_des_produits.services.ProduitService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ProduitController {

    private final ProduitService service;

    public ProduitController(ProduitService service) {
        this.service = service;
    }

    // GET / : affiche la liste des produits
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("produits", service.findAll());
        return "index";
    }


    @GetMapping("/nouveau")
    public String nouveau(Model model) {
        model.addAttribute("produit", new Produit());
        return "formulaire-produit";
    }


    @PostMapping("/enregistrer")
    public String enregistrer(@ModelAttribute Produit produit) {
        service.save(produit);
        return "redirect:/";
    }

    @GetMapping("/modifier/{id}")
    public String modifierForm(@PathVariable Long id, Model model) {
        model.addAttribute("produit", service.getById(id));
        return "formulaire-produit";
    }

    @PostMapping("/modifier/{id}")
    public String modifier(@PathVariable Long id, @ModelAttribute Produit produit) {
        produit.setId(id);
        service.save(produit);
        return "redirect:/";
    }

    @GetMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/";
    }
}
