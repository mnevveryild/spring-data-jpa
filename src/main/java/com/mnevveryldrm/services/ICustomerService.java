package com.mnevveryldrm.services;

import com.mnevveryldrm.dto.DtoCustomer;

public interface ICustomerService {

    public DtoCustomer findCustomerById(Long id);
}
