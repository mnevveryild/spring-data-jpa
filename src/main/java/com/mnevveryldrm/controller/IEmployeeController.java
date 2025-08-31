package com.mnevveryldrm.controller;

import com.mnevveryldrm.dto.DtoEmployee;

import java.util.List;

public interface IEmployeeController {

    public List<DtoEmployee> findAllEmployees();
}
