package com.mnevveryldrm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoAddress {
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public DtoCustomer getCustomer() {
        return customer;
    }

    public void setCustomer(DtoCustomer customer) {
        this.customer = customer;
    }

    private Long id;

    private String description;

    private DtoCustomer customer;

}
