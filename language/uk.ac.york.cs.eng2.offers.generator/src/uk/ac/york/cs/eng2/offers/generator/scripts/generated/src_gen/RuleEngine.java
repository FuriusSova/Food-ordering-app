public class RuleEngine {

  private List<Object> rules = new ArrayList<>();

  public RuleEngine() {
    rules.add(new Bakewell10());
    rules.add(new PizzaBundle());
    rules.add(new PizzaBOGO());
    rules.add(new ChristmasDiscount());
    rules.add(new ChocolateCakeDeal());
  }

  public void evaluate(Order order) {
    for (Object obj : rules) {
      if (obj instanceof Bakewell10Rule) {
        if (((Bakewell10Rule)obj).applies(order)) {
          ((Bakewell10Rule)obj).apply(order);
        }
        if (((PizzaBundleRule)obj).applies(order)) {
          ((PizzaBundleRule)obj).apply(order);
        }
        if (((PizzaBOGORule)obj).applies(order)) {
          ((PizzaBOGORule)obj).apply(order);
        }
        if (((ChristmasDiscountRule)obj).applies(order)) {
          ((ChristmasDiscountRule)obj).apply(order);
        }
        if (((ChocolateCakeDealRule)obj).applies(order)) {
          ((ChocolateCakeDealRule)obj).apply(order);
        }
      }
    }
  }
}
