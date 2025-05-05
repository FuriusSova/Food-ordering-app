public class ChristmasDiscount {

  public boolean applies(Order order) {
    if (!(order.getTotalPrice() >= 60.0)) return false;
    if (!(true)) return false;
    return true;
  }

  public void apply(Order order) {
    order.applyPercentageDiscount(10.0);
  }
}


