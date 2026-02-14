class Invoice {
    public String number;
    public String description;
    public Integer quantity;
    public Double price;

    public void setQuantity(Integer quantity) {
        if (quantity <= 0) {
            this.quantity = 0;
        } else {
            this.quantity = quantity;
        }
    }

    public void setPrice(Double price) {
        if (price <= 0) {
            this.price = 0.0;
        } else {
            this.price = price;
        }
    }

    public double getInvoiceAmount() {
        return quantity * price;
    }
}

public class LAB02 {
    public static void main(String[] args) {
       Invoice Inv1 = new Invoice();
       Inv1.setQuantity(100);
       Inv1.setPrice(100.1);
       System.out.println(Inv1.getInvoiceAmount());

    }
}