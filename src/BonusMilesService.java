public class BonusMilesService {
    public int calculate(double price, int bonus) {
        int miles = (int) Math.floor(price / bonus);
        return miles;
    }
}

