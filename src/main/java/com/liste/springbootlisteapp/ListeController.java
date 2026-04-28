package com.liste.springbootlisteapp;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class ListeController {
    private List<Einkaufsliste> items = new ArrayList<>();
    private Long idCounter = 0L;

    @GetMapping
    public List<Einkaufsliste> getItems() {         //Frontend kann vom Backend alle Items aus der Liste erhalten.
        return items;
    }

    @PostMapping
    public Einkaufsliste addItem(@RequestBody Einkaufsliste item) {
        item.setId(idCounter++);
        items.add(item);
        System.out.println("item hinzugefügt");
        return item;
    }

    @DeleteMapping("/{id}")
    public void deleteItem(@PathVariable Long id) {
        items.removeIf(item -> item.getId().equals(id));
    }

    @PutMapping("/{id}")
    public Einkaufsliste updateItem(@PathVariable Long id, @RequestBody Einkaufsliste item) {
        for (int i = 0; i < items.size(); i++) {
            Einkaufsliste it = items.get(i);
            if (it.getId().equals(id)) {
                it.setItem(item.getItem());
                it.setAbgehakt(item.isAbgehakt());
                return it;
            }
        }
        return null; //falls nichts gefunden.
    }

    @GetMapping("/{id}")
    public Einkaufsliste getItemById(@PathVariable Long id) {
        for (Einkaufsliste it : items) {
            if (it.getId().equals(id)) {
                return it;
            }
        }
        return null;
    }
}
