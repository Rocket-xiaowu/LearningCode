package senior.pojo;

import java.math.BigDecimal;

public class Account {
    private Integer id;
    private String name;
    private BigDecimal money;

    public Account(){}
    public Account(Integer id, String name, BigDecimal money)
    {
        this.id = id;
        this.name = name;
        this.money = money;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getMoney() {
        return money;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMoney(BigDecimal money) {
        this.money = money;
    }

    @Override
    public String toString()
    {
        return "id:"+id+" name:"+name+" money:"+money;
    }
}
