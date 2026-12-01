package src.main.java;

import java.util.List;
import java.util.Locale;

public class SalesReview {

  private static final int MINIMUM_UNITS_FOR_DISCOUNT = 10;
  private static final double QUANTITY_DISCOUNT = 0.90;
  private static final double VIP_DISCOUNT = 0.95;

  public static class Sale {

    private final String productName;
    private final double unitPrice;
    private final int quantity;

    public Sale(String productName, double unitPrice, int quantity) {
      this.productName = productName;
      this.unitPrice = unitPrice;
      this.quantity = quantity;
    }

    public String getProductName() {
      return productName;
    }

    public double getUnitPrice() {
      return unitPrice;
    }

    public int getQuantity() {
      return quantity;
    }
  }

  private record SaleSummary(double subtotal, int totalUnits, double finalTotal) {}

  private SaleSummary calculateSummary(List<Sale> sales, boolean isVip) {
    double subtotal = 0;
    int totalUnits = 0;

    for (Sale sale : sales) {
      subtotal += sale.getUnitPrice() * sale.getQuantity();
      totalUnits += sale.getQuantity();
    }

    double finalTotal = subtotal;

    if (totalUnits >= MINIMUM_UNITS_FOR_DISCOUNT) {
      finalTotal *= QUANTITY_DISCOUNT;
    }

    if (isVip) {
      finalTotal *= VIP_DISCOUNT;
    }

    return new SaleSummary(subtotal, totalUnits, finalTotal);
  }

  public double calc(List<Sale> sales, boolean isVip) {
    return calculateSummary(sales, isVip).finalTotal();
  }

  public void displaySalesSummary(List<Sale> sales, boolean isVip) {
    SaleSummary summary = calculateSummary(sales, isVip);

    for (Sale sale : sales) {
      double productTotal = sale.getUnitPrice() * sale.getQuantity();

      System.out.println(sale.getProductName() + ": " + productTotal);
    }

    System.out.printf(Locale.US, "Subtotal: %.2f%n", summary.subtotal());

    System.out.printf(Locale.US, "Total: %.2f%n", summary.finalTotal());
  }

  public static void main(String[] args) {
    SalesReview salesReview = new SalesReview();

    List<Sale> sales = List.of(new Sale("Mouse", 20, 3), new Sale("Keyboard", 50, 7));

    salesReview.displaySalesSummary(sales, true);
  }
}
