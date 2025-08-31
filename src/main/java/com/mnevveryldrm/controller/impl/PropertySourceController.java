package com.mnevveryldrm.controller.impl;

import com.mnevveryldrm.configuration.DataSource;
import com.mnevveryldrm.configuration.GlobalProperties;
import com.mnevveryldrm.configuration.Server;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@Getter
@Setter
@RestController
@RequestMapping("rest/api/property")
public class PropertySourceController {

    @Autowired
    private GlobalProperties globalProperties;


    @GetMapping("/datasource")
    public DataSource getDataSource() {

        return null;
    }

    @GetMapping(value = "/getServers")
    public List<Server> getServers(){
        System.out.println("KEY DEĞERİM : " + globalProperties.getKey());
        return globalProperties.getServers();
    }

}