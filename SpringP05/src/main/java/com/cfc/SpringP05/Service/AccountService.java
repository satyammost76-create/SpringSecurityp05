package com.cfc.SpringP05.Service;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Service
public class AccountService {
    @PreAuthorize("hasRole('USER')")
    public  String getbalance() {
        return  "your balance is =800000";
    }
    @PreAuthorize("hasRole('ADMIN')")
    public  String closeAccount() {
        return "close Account";
    }
    @PreAuthorize("hasRole('SUPERADMIN')")
    public  String deleteAccount() {
        return "Account is paramently deleted";

    }
    @PreAuthorize("hasAnyRole('ADMIN','SUPERADMIN')")
    public  String target() {
        return "Monthly traget achive karana ";
    }
    @PreAuthorize("isAuthenticated()")
    public  String contectnumber() {
        return "contect number is :  91038024";

    }

}
