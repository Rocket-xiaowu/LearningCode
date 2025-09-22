package com.pojo;

public class Brand {
    private Integer id;
    private String BrandName;
    private String CompanyName;
    private Integer ordered;
    private String description;
    private Integer status;

    public Brand() {
    }

    public Brand(Integer id, String BrandName, String CompanyName, Integer ordered, String description, Integer status) {
        this.id = id;
        this.BrandName = BrandName;
        this.CompanyName = CompanyName;
        this.ordered = ordered;
        this.description = description;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public String getBrandName() {
        return BrandName;
    }

    public String getCompanyName() {
        return CompanyName;
    }

    public Integer getOrdered() {
        return ordered;
    }

    public String getDescription() {
        return description;
    }

    public Integer getStatus() {
        return status;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setBrandName(String brandName) {
        BrandName = brandName;
    }

    public void setCompanyName(String companyName) {
        CompanyName = companyName;
    }

    public void setOrdered(Integer ordered) {
        this.ordered = ordered;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Brand{" +
                "id=" + id +
                ", BrandName='" + BrandName + '\'' +
                ", CompanyName='" + CompanyName + '\'' +
                ", ordered=" + ordered +
                ", description='" + description + '\'' +
                ", status=" + status +
                '}';
    }
}
