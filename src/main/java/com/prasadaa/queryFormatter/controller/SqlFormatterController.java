package com.prasadaa.queryFormatter.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.prasadaa.queryFormatter.service.SqlFormatterService;

@RestController
public class SqlFormatterController {
    private final SqlFormatterService service;

    public SqlFormatterController(SqlFormatterService service){
        this.service = service;
    }

    @PostMapping("/format")
    public String formatSql(@RequestBody String sql){
        return service.format(sql);
    }
    @PostMapping("/reformat")
    public String reformat(@RequestBody String sql){
        return service.reformat(sql);
    }

}
