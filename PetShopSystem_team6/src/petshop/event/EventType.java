package petshop.event;

/** Identifies the supported changes in the shop system. */
public enum EventType {
    PET_ADDED, PET_REMOVED, PET_ADOPTED, SUPPLY_ADDED,
    SUPPLY_REMOVED, STOCK_UPDATED, SALE_COMPLETED, CUSTOMER_ADDED,
    CUSTOMER_REMOVED, DATA_LOADED
}
