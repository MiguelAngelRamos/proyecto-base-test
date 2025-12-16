package cl.miguel.demo.domain.port;

public interface InventoryPort {
    boolean hasStock(String sku, int quantity);
    void decreaseStock(String sku, int quantity);
}
