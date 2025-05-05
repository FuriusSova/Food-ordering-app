public class Order {
  
  public double getTotalPrice() {
    return 0.0;
  }

  public boolean hasProductQuantity(String name, int amount) {
    return true;
  }

  public boolean hasProductWithTag(String tag) {
    return true;
  }

  public void applyPercentageDiscount(double percent) {
    System.out.println("Applied discount: " + percent + "%");
  }

  public void addFreeProduct(String product) {
    System.out.println("Added free product: " + product);
  }

  public void applyBundlePrice(String product, double price) {
    System.out.println("Applied bundle price for " + product + ": £" + price);
  }
}
