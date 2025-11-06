package com.tif.SchoolManagerServer.controller;

import com.tif.SchoolManagerServer.publist.*;
import com.tif.SchoolManagerServer.model.UserInfo;
import com.tif.SchoolManagerServer.service.userService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Optional;

@RestController
@RequestMapping("/user")
public class userController {
    private final userService uSer;

    @Autowired
    public userController(userService us) {
        this.uSer = us;
    }

    @GetMapping
    public String Welcome(){
        TestDemo();
        return "欢迎光临!";
    }

    private void TestDemo(){
        //创建发布者
        Publisher pub=new demoPublisher();
    }

    @GetMapping("/login")
    public Optional<UserInfo> login(String spar, String sps){
        return uSer.login(spar,sps);
    }
}