package com.tif.SchoolManagerServer.model;

import jakarta.persistence.*;
import lombok.Data;

//食材
@Data
@Entity
@Table(name = "ingredient")
public class ingredient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "code")
    public String code;     //编号
    @Column(name = "big_type")
    public String big_type; //大类
    @Column(name = "big_name")
    public String big_name; //大名称
    @Column(name = "name")
    public String name;     //名称
    @Column(name = "dt_create")
    public String dt_create; //生产日期
    @Column(name = "dt_len")
    public int dt_len;   //保质期
    @Column(name = "report_dir")
    public String report_dir;   //检验报告
    @Column(name = "belone_id")
    public int belone_id;   //归属公司
}