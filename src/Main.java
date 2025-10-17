public class Main {
    public static void main(String[] args) {
        BonusMilesService service = new BonusMilesService();
        //int price = 10_000; - зачем эта строчка?
        int miles = service.calculate(9999.99, 20);
        System.out.println(miles);
    }
}