package com.gestion.gestioncommandes.controller;

import com.gestion.gestioncommandes.entity.Product;
import com.gestion.gestioncommandes.repository.ProductRepository;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Ajouter un produit
    @PostMapping
    public Product ajouterProduit(@RequestBody Product product) {
        return productRepository.save(product);
    }

    // Afficher tous les produits
    @GetMapping
    public List<Product> afficherProduits() {
        return productRepository.findAll();
    }

    // Afficher un produit par son ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> afficherProduit(@PathVariable Long id) {

        return productRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Modifier un produit
    @PutMapping("/{id}")
    public ResponseEntity<Product> modifierProduit(
            @PathVariable Long id,
            @RequestBody Product product
    ) {

        return productRepository.findById(id)
                .map(produitExistant -> {

                    produitExistant.setName(product.getName());
                    produitExistant.setPrice(product.getPrice());

                    Product modifie = productRepository.save(produitExistant);

                    return ResponseEntity.ok(modifie);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Supprimer un produit
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerProduit(@PathVariable Long id) {

        if (!productRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        productRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
