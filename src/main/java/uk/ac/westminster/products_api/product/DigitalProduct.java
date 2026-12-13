package uk.ac.westminster.products_api.product;

// DigitalProduct IS-A product that has to be downloaded
public class DigitalProduct extends Product implements Discountable {
    private String downloadUrl;
    private double fileSizeMB;
    private double discountRate = 0;

    public DigitalProduct() {}

    public DigitalProduct(Long id, String name, double price, String downloadUrl, double fileSizeMB) {
        super(id, name, price);
        this.downloadUrl = downloadUrl;
        this.fileSizeMB = fileSizeMB;
    }

    public String getDownloadUrl() {
        return downloadUrl;
    }

    public double getFileSizeMB() {
        return fileSizeMB;
    }

    public void setDownloadUrl(String downloadUrl) {
        this.downloadUrl = downloadUrl;
    }

    public void setFileSizeMB(double fileSizeMB) {
        this.fileSizeMB = fileSizeMB;
    }

    @Override
    public String getSummary() { return "Digital: " + getName() + " | Download: " + downloadUrl; }

    @Override
    public void applyDiscount(double rate) {
        if (rate < 0 || rate > 0.20) {
            throw new IllegalArgumentException("Discount must be between 0 and 20%");
        }
        discountRate = rate;
    }

    @Override
    public double getDiscountedPrice() {
        return getPrice() * (1 - discountRate);
    }
}
