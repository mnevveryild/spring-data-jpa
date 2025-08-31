package com.mnevveryldrm.services;

import com.mnevveryldrm.dto.DtoEmployee;

import java.util.List;

public interface IEmployeeService {

    public List<DtoEmployee> findAllEmployees();
}