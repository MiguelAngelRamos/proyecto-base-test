package cl.miguel.demo.infrastructure.persistence;

import cl.miguel.demo.domain.port.InventoryPort;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class InMemoryInventoryRepository implements InventoryPort {

    private final Map<String, Integer> stock = new ConcurrentHashMap<>();

    public void seedStock(String sku, int quantity) {
        stock.put(sku, quantity);
    }

    @Override
    public boolean hasStock(String sku, int quantity) {
        return stock.getOrDefault(sku, 0) >= quantity;
    }

    @Override
    public void decreaseStock(String sku, int quantity) {
        stock.compute(sku, (k, v) -> v - quantity);
    }
}
