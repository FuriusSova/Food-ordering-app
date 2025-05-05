public class ChocolateCakeDeal {

  public boolean applies(Order order) {
    if (!(order.hasProductQuantity("Chocolate Cake", 0))) return false;
    if (!(order.getTotalPrice() >= 50.0)) return false;
    return true;
  }

  public void apply(Order order) {
    // Unknown action type
  }
}


