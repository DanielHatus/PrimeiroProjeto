package github.com.Danielhatus.api.controller;

import github.com.Danielhatus.api.ResponseDelete.ResponseDelete;
import github.com.Danielhatus.api.docs.DocControllerUsers;
import github.com.Danielhatus.api.dto.UsersDto;
import github.com.Danielhatus.api.model.Users;
import github.com.Danielhatus.api.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class UsersControllers implements DocControllerUsers{
   @Autowired
    private UsersService service;


   @GetMapping(produces = {
           MediaType.APPLICATION_JSON_VALUE,
           MediaType.APPLICATION_XML_VALUE})
           @Override

    public List<UsersDto> findAll() {
        return service.findAll();
    }


    @GetMapping(value = "{id}",
            produces={
            MediaType.APPLICATION_JSON_VALUE,
            MediaType.APPLICATION_XML_VALUE})
            @Override

    public UsersDto findById(@PathVariable("id") Long id) {
        return service.findById(id);
    }


    @PostMapping(
            consumes = {
            MediaType.APPLICATION_JSON_VALUE,
            MediaType.APPLICATION_XML_VALUE}

            ,produces ={
            MediaType.APPLICATION_JSON_VALUE,
            MediaType.APPLICATION_XML_VALUE})
            @Override

    public ResponseEntity<UsersDto> createUser(@RequestBody Users entity) {
        return ResponseEntity.created(null).body(service.createUsers(entity));
    }


    @PutMapping(
            consumes = {
            MediaType.APPLICATION_JSON_VALUE,
            MediaType.APPLICATION_XML_VALUE}

            ,produces ={
            MediaType.APPLICATION_JSON_VALUE,
            MediaType.APPLICATION_XML_VALUE})
            @Override

    public UsersDto updateUser( @RequestBody Users entity){
        return service.updateUsers(entity);
    }


    @DeleteMapping(value = "{id}"
            ,produces = {
            MediaType.APPLICATION_JSON_VALUE,
            MediaType.APPLICATION_XML_VALUE})
            @Override

    public ResponseEntity<ResponseDelete> deleteById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(service.deleteById(id));
    }

    @DeleteMapping(value = "/all"
            ,produces ={
            MediaType.APPLICATION_JSON_VALUE,
            MediaType.APPLICATION_XML_VALUE})
            @Override
    public ResponseEntity<ResponseDelete> deleteAll() {
        return ResponseEntity.ok(service.deleteAll());
    }
}
