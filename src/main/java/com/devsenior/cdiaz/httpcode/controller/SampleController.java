package com.devsenior.cdiaz.httpcode.controller;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sample")
public class SampleController {

    List<String> list = new ArrayList<>(List.of("Hola", "Mundo"));

    @GetMapping
    public ResponseEntity<List<String>> getAll() {
        // var list = List.of("Hola", "Mundo");
        // var list = List.<String>of();

        if (list.isEmpty()) {
            //return ResponseEntity.noContent().build();
            //return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        return ResponseEntity.ok(list);
    }

    @GetMapping("/{index}")
    public ResponseEntity<String> getByIndex(@PathVariable String index) {
        try {
            var indexInList = Integer.parseInt(index);
            var element = list.get(indexInList);

            return ResponseEntity.ok(element);
        } catch (IndexOutOfBoundsException e) {
            return ResponseEntity.noContent().build();
        } catch (NumberFormatException e) {
            return ResponseEntity.badRequest()
                    .body("El indice no puede ser convertido a numero");
        }
    }

    @PostMapping
    public ResponseEntity<Integer> create(@RequestBody String entity) {
        /*
        var h1 = House.builder()
                .address("Cra 1 # 2-03")
                .build();
        // h1 = new House(null, null, "Cra 1 # 2-03", false);
        var h2 = House.builder()
                .numWindows(4)
                .color("Azul")
                .haveGarage(true)
                .build();
        // h2 = new House("Azul", 4, null, true);
         */

        var index = list.size();
        list.add(entity);
        return ResponseEntity.created(URI.create("/api/sample/" + index))
                .body(index);
    }

}
