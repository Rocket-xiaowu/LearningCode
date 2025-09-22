package advanced.pojo;

public class Account {
    private Integer id;
    private String name;
    private double money;

    public Account(){}
    public Account(Integer id, String name, double money)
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

    public double getMoney() {
        return money;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMoney(double money) {
        this.money = money;
    }

    @Override
    public String toString()
    {
        return "id:"+id+" name:"+name+" money:"+money;
    }
}
