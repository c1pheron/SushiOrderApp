public class SushiRollFactory {

    public SushiRoll createRoll(int choice) {
        switch (choice) {
            case 1:
                return new CaliforniaRoll();
            case 2:
                return new PhiladelphiaRoll();
            case 3:
                return new DragonRoll();
            case 4:
                return new SpicyTunaRoll();
            case 5:
                return new VeggieRoll();
            default:
                return null;
        }
    }
}
