package com.mnevveryldrm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DtoHome {
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public List<DtoRoom> getRooms() {
        return rooms;
    }

    public void setRooms(List<DtoRoom> rooms) {
        this.rooms = rooms;
    }

    private Long id;

    private BigDecimal price;

    private List<DtoRoom> rooms = new ArrayList<>();
}
