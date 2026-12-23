package com.pluralsight.foodtruck.controllers;

import com.pluralsight.foodtruck.models.MenuItem;
import com.pluralsight.foodtruck.models.Truck;
import com.pluralsight.foodtruck.service.MenuItemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

// Receives every request for /menu-items and decides the answer.
// Ticket 1: this class is not a controller yet.
// add the annotations to make this a REST controller
// add the annotation to make this controller the endpoint for the url
//     http://localhost:8080/menu-items
// add the annotation to allow requests from another origin
@RestController
@RequestMapping("/menu-items")
@CrossOrigin
public class MenuItemController {
    // a menu item controller depends on the service layer
    private final MenuItemService menuItemService;

    public MenuItemController(MenuItemService menuItemService) {
        this.menuItemService = menuItemService;
    }
    // add a constructor so that Spring hands over the menuItemService

    // add the annotation for a GET action
    //     GET http://localhost:8080/menu-items
   @GetMapping
    public List<MenuItem> getAll() {
        return menuItemService.getAll();
    }

    // add the annotation for a GET action; the url includes the id
    //     GET http://localhost:8080/menu-items/3
    @GetMapping("/{id}")
    public MenuItem getById(@PathVariable int id) {
        MenuItem menuItem = menuItemService.getById(id);
        if (menuItem == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No truck with id " + id);
        }
        return menuItem;
    }

    // add the annotation for a POST action
    //     POST http://localhost:8080/menu-items     body: a menu item
    @PostMapping
    public ResponseEntity<MenuItem> create(@RequestBody MenuItem menuItem) {
        MenuItem saved = menuItemService.create(menuItem);
        return ResponseEntity.status(201).body(saved);
    }

    // add the annotation for a PUT action; the url includes the id
    //     PUT http://localhost:8080/menu-items/3     body: a menu item
    @PutMapping("/{id}")
    public MenuItem update(@PathVariable int id, @RequestBody MenuItem menuItem) {
        MenuItem updated = menuItemService.update(id, menuItem);
        if (updated == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No truck with id " + id);
        }
        return updated;
    }

    // add the annotation for a DELETE action; the url includes the id
    //     DELETE http://localhost:8080/menu-items/3
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        if (menuItemService.getById(id) == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No menu item with id " + id);
        }
        menuItemService.delete(id);
        return ResponseEntity.noContent().build();
        }
}
