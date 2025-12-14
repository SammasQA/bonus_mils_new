public class BonusMilesService {
    public int calculate(int price){
        if (price > 0) {
            int bonusMiles = price / 20;
            return bonusMiles;
        } else {
            return 0;
        }

    }
}
