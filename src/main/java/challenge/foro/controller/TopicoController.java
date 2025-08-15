package challenge.foro.controller;

import challenge.foro.topico.*;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.TransactionScoped;
import jakarta.validation.Valid;
import lombok.extern.java.Log;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.Optional;

@RestController
@RequestMapping("/topico")
public class TopicoController {

    @Autowired
    public TopicoRepository repository;

    @Transactional
    @PostMapping
    public ResponseEntity crear(@RequestBody @Valid DatosNuevoTopico json, UriComponentsBuilder uriComponentsBuilder){
        Topico topico = new Topico(json);
        repository.save(topico);
        URI uri = uriComponentsBuilder.path("/topico/${id}").buildAndExpand(topico.getId()).toUri();
        return ResponseEntity.created(uri).body(new DatosDetalleTopico(topico));
    }

    @GetMapping
    public ResponseEntity<Page<DatosListarTopico>> listar(@PageableDefault (size = 10, sort = {"fechaDeCreacion"}) Pageable pageable){
        Page page = repository.findAllByEstadoTrue(pageable).map(DatosListarTopico::new);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity detallar(@PathVariable @Valid Long id){
        Topico topico = repository.getReferenceById(id);

        return ResponseEntity.ok(new DatosDetalleTopico(topico));
    }

    @Transactional
    @PutMapping("/{id}")
    public ResponseEntity actualizar(@PathVariable Long id, @RequestBody @Valid DatosActualizarTopico datosActualizarTopico){
//        Topico topico = repository.getReferenceById(datosActualizarTopico.id());
//        Optional<Topico> optionalTopico = repository.getReferenceById(datosActualizarTopico.id())
//        topico.actualizarTopico(datosActualizarTopico);

        Optional<Topico> optionalTopico = repository.findById(datosActualizarTopico.id());
        if (optionalTopico.isPresent()){
            Topico topico = repository.getReferenceById(optionalTopico.get().getId());
            topico.actualizarTopico(datosActualizarTopico);
        } else {
            System.out.println(new EntityNotFoundException("Topico no encontrado"));
        }
        return ResponseEntity.ok(new DatosActualizarTopico(optionalTopico.get()));
    }

    @Transactional
    @DeleteMapping("/{id}")
    public ResponseEntity borrar(@PathVariable Long id){
        repository.deleteById(id);

        return ResponseEntity.noContent().build();

    }

}
