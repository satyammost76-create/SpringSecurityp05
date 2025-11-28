package com.cfc.SpringP05.Controller;

import com.cfc.SpringP05.Service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ap")
public class AccountController {
    @Autowired
     private AccountService service;
    @GetMapping("/balance")
    public  String getbalance() {
        return service.getbalance();

    }
    @PostMapping("/account")
    public  String closeAcoount() {
        return service.closeAccount();

    }
    @PostMapping("/accounted")
    public  String deleteAccount() {
        return service.deleteAccount();

    }
    @GetMapping("/about")
    public  String about() {
        return "Bank manager is as : satyam kumar";

    }
    @PostMapping("/target")
    public  String target() {
        return service.target();

    }
    @GetMapping("/Contect")
    public  String contectnumber() {
        return service.contectnumber();

    }
}
