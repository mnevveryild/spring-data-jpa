package com.mnevveryldrm.services;

import com.mnevveryldrm.dto.DtoAddress;

public interface IAddressService {

    public DtoAddress findAddressById(Long id);
}