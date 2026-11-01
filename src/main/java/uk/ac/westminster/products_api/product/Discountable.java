package uk.ac.westminster.products_api.product;

public interface Discountable {
    void applyDiscount(double rate);
    double getDiscountedPrice();
}
