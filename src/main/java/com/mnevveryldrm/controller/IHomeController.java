package com.mnevveryldrm.controller;

import com.mnevveryldrm.dto.DtoHome;

public interface IHomeController {

    public DtoHome findHomeById(Long id);
}