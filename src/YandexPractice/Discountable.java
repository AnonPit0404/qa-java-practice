package YandexPractice;

public interface Discountable {

    default double getDiscount(){
        return 0;
    }
}
