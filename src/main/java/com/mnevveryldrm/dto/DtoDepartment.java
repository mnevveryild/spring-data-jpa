package com.mnevveryldrm.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data

public class DtoDepartment {
    public DtoDepartment(Long id, String departmentName) {
        this.id = id;
        this.departmentName = departmentName;
    }

    public DtoDepartment() {
    }

    private Long id;

    private String departmentName;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }
}