package com.tif.SchoolManagerServer.model;

import com.tif.SchoolManagerServer.extra.enumCls;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="users")
public class UserInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public int id;
    @Column(name = "code", unique = true, nullable = false)
    public String code;
    @Column(name = "name", nullable = false)
    public String name;
    @Column(name = "pass", nullable = false)
    public String pass;
    @Column(name = "addr", nullable = false)
    public String addr;
    @Column(name = "card", length = 18, unique = true, nullable = false)
    public String card;
    @Column(name = "sex", nullable = false)
    public String sex;
    @Column(name = "phone", length = 11, unique = true, nullable = false)
    public String phone;
    @Column(name = "depart", nullable = false)
    public String depart;
    @Column(name = "duty", nullable = false)
    public String duty;
    @Column(name = "school", nullable = false)
    public String school;
    @Column(name = "major", nullable = false)
    public String major;
    @Enumerated(EnumType.ORDINAL)
    @Column(name = "user_type", nullable = false)
    public enumCls.UserType userType;
    @Column(name = "remark")
    public String remark;
}