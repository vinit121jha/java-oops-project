
abstract class Product {

    private String productname;
    private double price;

    public Product(String productname, double price) {
        this.productname = productname;
        this.price = price;
    }

    public String getproductname() {
        return productname;
    }

    public double getprice() {
        return price;
    }

    @Override
    public String toString() {
        return productname + "=>" + price;
    }

}

class mens extends Product {

    public mens(String productname, double price) {
        super(productname, price);
    }
}

class womens extends Product {

    public womens(String productname, double price) {
        super(productname, price);
    }
}

class perfume extends Product {

    public perfume(String productname, double price) {
        super(productname, price);
    }
}

class discount {

    private double discount;

    public discount(double discount) {
        this.discount = discount;
    }

    public double getdiscount() {
        return discount;

    }
}

public class main {

    public static void main(String[] args) {

        mens m1 = new mens("Tshirt", 2999);
        womens w1 = new womens("Gown", 1599);
        perfume p1 = new perfume("perfume", 699);
        discount d1 = new discount(10);

        double totalprice = m1.getprice() + w1.getprice() + p1.getprice();
        double afterdiscount = (totalprice * d1.getdiscount()) / 100;
        double finalPrice = totalprice - afterdiscount;

        System.out.println("----- Bill Details -----");
        System.out.println(m1);
        System.out.println(w1);
        System.out.println(p1);
        System.out.println("discount given" + "=>" + d1.getdiscount() + "%");
        System.out.println("Final Price After Discount =>" + finalPrice);

    }
}
