package com.tif.SchoolManagerServer.service;

import com.tif.SchoolManagerServer.model.UserInfo;
import com.tif.SchoolManagerServer.repository.userRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class userService{
    private final userRepository uRep;

    @Autowired
    public userService(userRepository ur) {
        this.uRep = ur;
    }

    //登录
    public Optional<UserInfo> login(String spar, String sp){
        return uRep.login(spar,sp);
    }

    public List<UserInfo> getAllUsers(){
        return uRep.findAll();
    }
}