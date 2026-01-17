import model.Apple;
import model.Food;
import model.Meat;
import model.constants.Colour;
import service.ShoppingCart;

public class Main {

    public static void main(String[] args) {
        Food meat = new Meat(5, 100);
        Food redApples = new Apple(10, 50, Colour.RED);
        Food greenApples = new Apple(8, 60, Colour.GREEN);

        Food[] foods = {meat, redApples, greenApples};

        ShoppingCart cart = new ShoppingCart(foods);
        System.out.println("Общая сумма товаров без скидки " + cart.getTotalPriceWithoutDiscount() + " рублей");
        System.out.println("Общая сумма товара в корзине со скидкой " + cart.getTotalPriceWithDiscount() + " рублей");
        System.out.println("Общая сумма всех вегетарианских продуктов в корзине без скидки " + cart.getTotalPriceVegetarianWithoutDiscount() + " рублей");

    }
}
