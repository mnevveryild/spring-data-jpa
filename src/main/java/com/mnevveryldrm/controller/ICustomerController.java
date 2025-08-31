package com.mnevveryldrm.controller;

import com.mnevveryldrm.dto.DtoCustomer;

public interface ICustomerController {

    public DtoCustomer findCustomerById(Long id);
}
