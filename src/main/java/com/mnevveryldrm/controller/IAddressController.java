package com.mnevveryldrm.controller;

import com.mnevveryldrm.dto.DtoAddress;

public interface IAddressController {

    public DtoAddress findAddressById(Long id);
}
