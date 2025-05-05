public class Bakewell10 {

  public boolean applies(Order order) {
    if (!(true)) return false;
    if (!(order.hasProductQuantity("Bakewell Tart", 0))) return false;
    if (!(true)) return false;
    if (!(true)) return false;
    return true;
  }

  public void apply(Order order) {
    order.applyPercentageDiscount(10.0);
  }
}


