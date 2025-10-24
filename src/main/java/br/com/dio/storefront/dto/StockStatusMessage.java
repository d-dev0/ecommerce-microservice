package br.com.dio.storefront.dto;

public class StockStatusMessage {
    private Long id;
    private Boolean active;

    public StockStatusMessage() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
}
