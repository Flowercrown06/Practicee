package mentor_lesson10;

public enum Meat {
    RED_MEAT(100),
    FISH_MEAT(200),
    POULTRY_MEAT(150);

    private final Integer weight;

    Meat(Integer weight) {
        this.weight = weight;
    }

    public Integer getWeight() {
        return weight;
    }
}
