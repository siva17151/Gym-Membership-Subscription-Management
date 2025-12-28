package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/MembershipType")
public class MembershipTypeController {
    @RequestMapping("{id}")
    public String getMembershiptype(@PathVariable Long id){
        return  "MembershipType " + id;
    }
    
}
