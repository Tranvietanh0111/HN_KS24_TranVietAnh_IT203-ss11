package CoffeeShop;
public class Main {
    public static void main(String[] args) {
        Drink[] drinks = new Drink[3];
        drinks[0] = new Coffee("1", "Bạc sỉu", 30000, true);
        drinks[1] = new FruitJuice("2", "Nước cam", 40000, 10);
        drinks[2] = null;

        System.out.println("Hóa đơn đồ uóng");
        for (int i = 0; i < drinks.length; i++) {
            if (drinks[i] != null) {
                drinks[i].displayInfo();
                if (drinks[i] instanceof IMixable) {
                    ((IMixable) drinks[i]).mix();
                }
                System.out.println("Thành tiền:" + drinks[i].calculatePrice() + " vnd");
            }
        }
    }
}