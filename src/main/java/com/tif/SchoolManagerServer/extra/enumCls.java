package com.tif.SchoolManagerServer.extra;

import com.fasterxml.jackson.databind.node.ObjectNode;

public class enumCls {
    //user type:用户类型
    public enum UserType {
        uStu, //学生
        uTear, //教师
        uSec,  //安保
        uExt,  //外聘
        uSupp  //食堂
    }

    //食物类型
    public enum FoodType {
        fVege,  //蔬菜
        fMeat,  //肉
        fRice,  //米
        fEgg,   //鸡蛋
        fTofu,  //豆腐
        fDrie,  //干货
        fSund   //杂货
    }

    //公司类型
    public enum CompType {
        cVege,  //蔬菜
        cMeat,  //肉
        cRice,  //米
        cEgg,   //鸡蛋
        cTofu,  //豆腐
        cDrie,  //干货
        cSund   //杂货
    }
}
