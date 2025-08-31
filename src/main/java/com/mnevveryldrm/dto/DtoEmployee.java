package com.mnevveryldrm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DtoEmployee {
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public DtoDepartment getDepartment() {
        return department;
    }

    public void setDepartment(DtoDepartment department) {
        this.department = department;
    }

    private Long id;

    private String name;

    private DtoDepartment department;
}
