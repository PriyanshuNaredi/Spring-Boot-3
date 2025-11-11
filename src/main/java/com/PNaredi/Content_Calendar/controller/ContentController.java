package com.PNaredi.Content_Calendar.controller;

import com.PNaredi.Content_Calendar.model.Content;
import com.PNaredi.Content_Calendar.model.Status;
import com.PNaredi.Content_Calendar.repository.ContentCollectionRepository;
import com.PNaredi.Content_Calendar.repository.ContentJdbcTemplateRepository;
import com.PNaredi.Content_Calendar.repository.ContentRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/content")
@CrossOrigin // Annotation for permitting cross-origin requests on specific handler classes and/or handler methods.
public class ContentController
{
//    Moving from inline memory to Database
//    private final ContentCollectionRepository repository;
//

//    JDBC Template Repository use for DB Connect and CRUD Operations
//    private final ContentJdbcTemplateRepository repository;

    private final ContentRepository repository;

    //    dependency injection
//    public  ContentController(ContentCollectionRepository contentCollectionRepository)
//    {
//        this.repository = contentCollectionRepository;
//    }

    public  ContentController(ContentRepository contentCollectionRepository)
    {
        this.repository = contentCollectionRepository;
    }

    //    make a GET request and find all the pieces of content in the system
    @GetMapping("") // "" path because we already defined @RequestMapping("/api/content")
    public List<Content> findAll(){

        return repository.findAll();
    }

//    TODO: CRUD, Filter by, Sorting

    @GetMapping("/{id}")
    public Content findById(@PathVariable Integer id)
    {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,  "Content not found."));
    }

//    POST
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("") // same as findAll()
    public void create(@Valid @RequestBody Content content) // @RequestBody - Annotation indicating a method parameter should be bound to the body of the web request.
    {
        repository.save(content);
    }

    // Update
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PutMapping("/{id}")
    public void update(@RequestBody Content content, @PathVariable Integer id)
    {
        if(!repository.existsById(id)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,  "Content not found.");
        }
        repository.save(content);
    }

    // Delete
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id)
    {
        repository.deleteById(id);
    }

//    Find by specific key word
    @GetMapping("/filter/{keyword}")
    public List<Content> findByTitle(@PathVariable String keyword)
    {
        return repository.findAllByTitleContains(keyword);
    }

    //
    @GetMapping("/filter/status/{status}")
    public List<Content> findByStatus(@PathVariable Status status)
    {
        return repository.listByStatusEquals(
                status
        );
    }

}









