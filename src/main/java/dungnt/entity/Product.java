package dungnt.entity;

import dungnt.util.ValidationUtils;

import java.math.BigDecimal;
import java.util.Optional;

public class Product implements BaseEntity<Integer> {
    private Integer id;
    private String sku;
    private Optional<Category> category;
    private String name;
    private String unit;
    private BigDecimal salePrice;
    private BigDecimal costPrice;
    private int minStock;
    private BigDecimal vatRate;
    private boolean active = true;
    private String imagePath;
    private Integer totalImportedQty = 0;
    private BigDecimal totalImportedCost = BigDecimal.ZERO;


    public Product(String sku, Optional<Category> category, String name, String unit, BigDecimal salePrice, BigDecimal costPrice, int minStock, BigDecimal vatRate, boolean active) {
        this.sku = sku;
        this.category = category;
        this.name = ValidationUtils.requireNonBlank(name, "Name");
        this.unit = ValidationUtils.requireNonBlank(unit, "Unit");
        this.salePrice = ValidationUtils.requireNonNegative(salePrice, "Sale Price");
        this.costPrice = ValidationUtils.requirePositive(costPrice, "Cost Price");
        this.minStock = ValidationUtils.requireNonNull(minStock, "Min Stock");
        this.vatRate = ValidationUtils.requireInRange(ValidationUtils.requireNonNull(vatRate, "VAT Rate"), BigDecimal.ZERO, BigDecimal.valueOf(100), "VAT Rate");
        this.active = active;

    }

    public Product (Integer id, String name, BigDecimal salePrice){
        this.id = id;
        this.name = name;
        this.salePrice = salePrice;
    }

    public Product() {
    }

    @Override
    public Integer getID() {
        return this.id;
    }

    @Override
    public void setID(Integer id) {
        this.id = id;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getSku() {
        return sku;
    }

    public Optional<Category> getCategory() {
        return category;
    }

    public String getName() {
        return name;
    }

    public String getUnit() {
        return unit;
    }

    public BigDecimal getSalePrice() {
        return salePrice;
    }

    public BigDecimal getCostPrice() {
        return costPrice;
    }


    public int getMinStock() {
        return minStock;
    }

    public BigDecimal getVatRate() {
        return vatRate;
    }

    public boolean isActive() {
        return active;
    }

    public void setCategory(Optional<Category> category) {
        this.category = category;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public void setSalePrice(BigDecimal salePrice) {
        this.salePrice = salePrice;
    }

    public void setCostPrice(BigDecimal costPrice) {
        this.costPrice = costPrice;
    }

    public void setMinStock(int minStock) {
        this.minStock = minStock;
    }

    public void setVatRate(BigDecimal vatRate) {
        this.vatRate = vatRate;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Integer getTotalImportedQty() {
        return totalImportedQty;
    }

    public void setTotalImportedQty(Integer totalImportedQty) {
        this.totalImportedQty = totalImportedQty;
    }

    public BigDecimal getTotalImportedCost() {
        return totalImportedCost;
    }

    public void setTotalImportedCost(BigDecimal totalImportedCost) {
        this.totalImportedCost = totalImportedCost;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    @Override
    public String toString() {
        return "Product{" + "id=" + id + ", sku='" + sku + '\'' + ", category=" + category + ", name='" + name + '\'' + ", unit='" + unit + '\'' + ", salePrice=" + salePrice + ", costPrice=" + costPrice + ", minStock=" + minStock + ", vatRate=" + vatRate + ", active=" + active + '}';
    }

    /**
     * Lợi nhuận đơn vị = giá bán - giá vốn.
     */
    public BigDecimal getProfitPerUnit() {
        if (salePrice == null || costPrice == null) return BigDecimal.ZERO;
        return salePrice.subtract(costPrice);
    }

    /**
     * % tỷ suất lợi nhuận gộp = (lợi nhuận gộp *100%) / giá bán
     */
    public BigDecimal getProfitMarginPercent() {
        if (salePrice == null || salePrice.signum() == 0) return BigDecimal.ZERO;
        return getProfitPerUnit()
                .multiply(BigDecimal.valueOf(100))
                .divide(salePrice, 2, java.math.RoundingMode.HALF_UP);
    }

}
