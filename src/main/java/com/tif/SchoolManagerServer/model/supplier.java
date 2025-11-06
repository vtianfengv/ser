package com.tif.SchoolManagerServer.model;

import com.tif.SchoolManagerServer.extra.enumCls;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "suppliers")
public class supplier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "code")
    public String code;    //编号
    @Column(name = "legal")
    public String legal;    //法人
    @Column(name = "com_name")
    public String comName;  //公司名称
    @Column(name = "phone")
    public String phone;  //电话
    @Column(name = "addr")
    public String addr;     //公司地址
    @Column(name = "est_dt")
    public String estDt;    //成立日期
    @Column(name = "food_lic")
    public String foodLic;  //食品许可证
    @Column(name = "food_lic_end")
    public String foodLicEnd;  //食品许可证到期时间
    @Column(name = "busi_lic")
    public String busiLic;  //营业执照
    @Column(name = "busi_lic_end")
    public String busiLicEnd;  //营业执照到期时间
    @Enumerated(EnumType.ORDINAL)
    @Column(name = "comp_type")
    public enumCls.CompType compType;  //公司类型
}