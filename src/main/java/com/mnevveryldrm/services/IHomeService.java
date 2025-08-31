package com.mnevveryldrm.services;

import com.mnevveryldrm.dto.DtoHome;

public interface IHomeService {

    public DtoHome findHomeById(Long id);
}
