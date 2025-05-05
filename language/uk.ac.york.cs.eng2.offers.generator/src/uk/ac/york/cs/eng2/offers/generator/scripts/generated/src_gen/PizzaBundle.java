public class PizzaBundle {

  public boolean applies(Order order) {
    if (!(order.hasProductQuantity("Pizza", 2))) return false;
    if (!(order.hasProductQuantity("Ice Cream", 1))) return false;
    if (!(true)) return false;
    if (!(true)) return false;
    return true;
  }

  public void apply(Order order) {
    order.applyBundlePrice("Pizza", 10.0);
    order.addFreeProduct(\"Ice Cream\");
  }
}


