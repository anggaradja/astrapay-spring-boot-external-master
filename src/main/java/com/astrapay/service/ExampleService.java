package com.astrapay.service;

import com.astrapay.dto.ExampleDto;
import com.astrapay.exception.ExampleException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ExampleService {

    private final List<ExampleDto> dataList = new ArrayList<>();

    public String sayHello(ExampleDto dto) throws ExampleException {
        return "Hello, " + dto.getName() + "! " + dto.getDescription();
    }

    public String create(ExampleDto dto) throws ExampleException {
        // Cek duplikat
        for (ExampleDto data : dataList) {
            if (data.getName().equalsIgnoreCase(dto.getName())) {
                throw new ExampleException("Data dengan nama tersebut sudah ada.");
            }
        }
        dataList.add(dto);
        return "Data berhasil ditambahkan.";
    }

    public String update(String name, ExampleDto dto) throws ExampleException {
        for (int i = 0; i < dataList.size(); i++) {
            if (dataList.get(i).getName().equalsIgnoreCase(name)) {
                dataList.set(i, dto);
                return "Data berhasil diperbarui.";
            }
        }
        throw new ExampleException("Data tidak ditemukan untuk update.");
    }

    public String delete(String name) throws ExampleException {
        boolean removed = dataList.removeIf(data -> data.getName().equalsIgnoreCase(name));
        if (!removed) {
            throw new ExampleException("Data tidak ditemukan untuk dihapus.");
        }
        return "Data berhasil dihapus.";
    }

    public List<ExampleDto> getAll() {
        return dataList;
    }
}
