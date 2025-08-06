package com.astrapay.controller;

import com.astrapay.dto.ExampleDto;
import com.astrapay.exception.ExampleException;
import com.astrapay.service.ExampleService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

@Api(value = "ExampleController")
@RestController
@RequestMapping("/example")
public class ExampleController {

    private static final Logger log = LoggerFactory.getLogger(ExampleController.class);

    private final ExampleService exampleService;
    private final List<ExampleDto> dataList = new ArrayList<>();

    @Autowired
    public ExampleController(ExampleService exampleService) {
        this.exampleService = exampleService;
    }

    // GET dengan query param
    @ApiOperation(value = "Say Hello", notes = "Returns a greeting based on the name and description.")
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = "Success"),
        @ApiResponse(code = 400, message = "Bad Request")
    })
    @GetMapping("/hello")
    public ResponseEntity<String> sayHello(@RequestParam String name, @RequestParam String description) {
        log.info("Incoming hello Request from {}", name);
        try {
            ExampleDto exampleDto = new ExampleDto();
            exampleDto.setName(name);
            exampleDto.setDescription(description);
            return ResponseEntity.ok(exampleService.sayHello(exampleDto));
        } catch (ExampleException e) {
            log.error("Error in sayHello: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    // POST - Tambah data baru
    @ApiOperation(value = "Create Example", notes = "Creates new Example data in memory")
    @ApiResponses(value = {
        @ApiResponse(code = 200, message = "Data created"),
        @ApiResponse(code = 409, message = "Duplicate name")
    })
    @PostMapping("/hello")
    public ResponseEntity<String> create(@RequestBody ExampleDto dto) {
        for (ExampleDto data : dataList) {
            if (data.getName().equalsIgnoreCase(dto.getName())) {
                log.warn("Duplicate name attempted: {}", dto.getName());
                return ResponseEntity.status(HttpStatus.CONFLICT).body("Name already exists");
            }
        }
        dataList.add(dto);
        log.info("Data created: {}", dto.getName());
        return ResponseEntity.ok("Created: " + dto.getName() + " - " + dto.getDescription());
    }

    // GET - Ambil semua data
    @ApiOperation(value = "Get All", notes = "Returns all Example data")
    @GetMapping
    public ResponseEntity<List<ExampleDto>> getAll() {
        return ResponseEntity.ok(dataList);
    }

    // DELETE - Hapus data berdasarkan nama
    @DeleteMapping("/hello")
    public ResponseEntity<String> delete(@RequestParam String name) {
        boolean removed = dataList.removeIf(data -> data.getName().equalsIgnoreCase(name));

        if (removed) {
            log.info("Deleted data with name: {}", name);
            return ResponseEntity.ok("Deleted: " + name);
        } else {
            log.warn("No data found with name: {}", name);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Name not found: " + name);
        }
    }

}
