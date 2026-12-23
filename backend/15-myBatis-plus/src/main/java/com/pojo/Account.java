package com.pojo;

import com.baomidou.mybatisplus.annotation.*;

import java.math.BigDecimal;

@TableName("account")
public class Account {
//    默认是雪花算法ASSIGN_ID
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String name;
    @TableField(value = "money",select = false)// 指定数据库字段名,防止命名冲突
    private BigDecimal money;

//    逻辑删除
    @TableLogic(value = "0",delval = "1")
    private Integer deleted;
//    乐观锁变量
    @Version
    private Integer version;

//    实体类有，数据库没有，防止查询时带入
    @TableField(exist = false)
    private Boolean online;

    public Account() {
    }
    public Account(Integer id, String name, BigDecimal money) {
        this.id = id;
        this.name = name;
        this.money = money;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getMoney() {
        return money;
    }

    public void setMoney(BigDecimal money) {
        this.money = money;
    }
    @Override
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", money=" + money;
    }
}
