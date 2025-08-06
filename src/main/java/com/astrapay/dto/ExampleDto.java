package com.astrapay.dto;

import java.util.ArrayList;
import java.util.List;

import javax.validation.constraints.NotEmpty;

import org.springframework.web.bind.annotation.GetMapping;

public class ExampleDto {

    @NotEmpty
    private String name;
    private String description;

    // Getter dan Setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
@GetMapping("/list")
public List<ExampleDto> getList() {
    List<ExampleDto> list = new ArrayList<>();

    ExampleDto dto1 = new ExampleDto();
    dto1.setName("Silfia");
    dto1.setDescription("Frontend Dev");
    list.add(dto1);

    ExampleDto dto2 = new ExampleDto();
    dto2.setName("Madeamang");
    dto2.setDescription("Backend Dev");
    list.add(dto2);

    return list;
}

}
