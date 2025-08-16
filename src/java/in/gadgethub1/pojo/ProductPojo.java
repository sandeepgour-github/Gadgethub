/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package in.gadgethub1.pojo;

import java.io.InputStream;

/**
 *
 * @author DELL
 */
public class ProductPojo {

    private String proId;
    private String proName;
    private String proType;
    private String proInfo;
    private double proPrice;
    private int proQuantity;
    private InputStream proImages;
    public ProductPojo(String proId, String proName, String proType, String proInfo, double proPrice, int proQuantity, InputStream proImages) {
        this.proId = proId;
        this.proName = proName;
        this.proType = proType;
        this.proInfo = proInfo;
        this.proPrice = proPrice;
        this.proQuantity = proQuantity;
        this.proImages = proImages;
    }

    public ProductPojo() {
    }

    public String getProId() {
        return proId;
    }

    public void setProId(String proId) {
        this.proId = proId;
    }

    public String getProName() {
        return proName;
    }

    public void setProName(String proName) {
        this.proName = proName;
    }

    public String getProType() {
        return proType;
    }

    public void setProType(String proType) {
        this.proType = proType;
    }

    public String getProInfo() {
        return proInfo;
    }

    public void setProInfo(String proInfo) {
        this.proInfo = proInfo;
    }

    public double getProPrice() {
        return proPrice;
    }

    public void setProPrice(double proPrice) {
        this.proPrice = proPrice;
    }

    public int getProQuantity() {
        return proQuantity;
    }

    public void setProQuantity(int proQuantity) {
        this.proQuantity = proQuantity;
    }

    public InputStream getProImages() {
        return proImages;
    }

    public void setProImages(InputStream proImages) {
        this.proImages = proImages;
    }
    @Override
    public String toString() {
        return "ProductPojo{" + "proId=" + proId + ", proName=" + proName + ", proType=" + proType + ", proInfo=" + proInfo + ", proPrice=" + proPrice + ", proQuantity=" + proQuantity + ", proImages=" + proImages + '}';
    }
}
