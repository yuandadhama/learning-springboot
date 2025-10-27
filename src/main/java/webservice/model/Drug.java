package webservice.model;

public class Drug {
  private int drugId;
  private String drugName;
  private double price;
  private int stock;

  // Getter & Setter
  public int getDrugId() {
    return drugId;
  }

  public void setDrugId(int drugId) {
    this.drugId = drugId;
  }

  public String getDrugName() {
    return drugName;
  }

  public void setDrugName(String drugName) {
    this.drugName = drugName;
  }

  public double getPrice() {
    return price;
  }

  public void setPrice(double price) {
    this.price = price;
  }

  public int getStock() {
    return stock;
  }

  public void setStock(int stock) {
    this.stock = stock;
  }
}
