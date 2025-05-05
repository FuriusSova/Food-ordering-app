public class PizzaBOGO {

  public boolean applies(Order order) {
    if (!(true)) return false;
    if (!(order.hasProductQuantity("Pizza", 2))) return false;
    return true;
  }

  public void apply(Order order) {
    order.addFreeProduct(\"Pizza\");
  }
}


