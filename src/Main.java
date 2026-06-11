
void main() {
    List<Order> orders = List.of(
            new Order("Laptop", 1200.0),
            new Order("Smartphone", 800.0),
            new Order("Laptop", 1500.0),
            new Order("Tablet", 500.0),
            new Order("Smartphone", 900.0)
    );

    Map<String, Double> totalCostByProduct = orders.stream().
            collect(Collectors.groupingBy(
                    Order::getProduct,
                    Collectors.summingDouble(Order::getCost)
            ));

    List<Map.Entry<String, Double>> top3 = totalCostByProduct.entrySet().stream()
            .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
            .limit(3)
            .toList();

    System.out.println("Три самых дорогих продукта и их общая стоимость:");
    top3.forEach(entry -> System.out.println(
            entry.getKey() + " -> " + entry.getValue()
    ));

}


