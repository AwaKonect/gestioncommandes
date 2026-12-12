package com.gestion.gestioncommandes.controller;

import com.gestion.gestioncommandes.entity.Client;
import com.gestion.gestioncommandes.entity.Order;
import com.gestion.gestioncommandes.entity.OrderDetail;
import com.gestion.gestioncommandes.entity.Product;
import com.gestion.gestioncommandes.repository.ClientRepository;
import com.gestion.gestioncommandes.repository.OrderRepository;
import com.gestion.gestioncommandes.repository.ProductRepository;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderRepository orderRepository;
    private final ClientRepository clientRepository;
    private final ProductRepository productRepository;

    public OrderController(OrderRepository orderRepository,
                           ClientRepository clientRepository,
                           ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.clientRepository = clientRepository;
        this.productRepository = productRepository;
    }

    @PostMapping
    public Order ajouterOrder(@RequestBody Order order) {
        Client client = clientRepository.findById(order.getClient().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Client introuvable"));
        order.setClient(client);

        List<OrderDetail> details = order.getOrderDetails();
        if (details != null) {
            for (OrderDetail detail : details) {
                Product product = productRepository.findById(detail.getProduct().getId())
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produit introuvable"));
                detail.setProduct(product);
                detail.setOrder(order);
            }
        }

        return orderRepository.save(order);
    }

    @GetMapping
    public List<Order> afficherOrders() {
        return orderRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> afficherOrder(@PathVariable Long id) {
        return orderRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Order> modifierOrder(
            @PathVariable Long id,
            @RequestBody Order order
    ) {
        return orderRepository.findById(id)
                .map(orderExistant -> {
                    orderExistant.setDate(order.getDate());
                    orderExistant.setClient(order.getClient());

                    Order modifie = orderRepository.save(orderExistant);

                    return ResponseEntity.ok(modifie);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerOrder(@PathVariable Long id) {
        if (!orderRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        orderRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
