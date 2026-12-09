package hw3;

class Pizza {
    private String size;
    private String dough;
    private boolean cheese;
    private boolean pepperoni;
    private boolean mushrooms;

    private Pizza(Builder b) {
        this.size = b.size;
        this.dough = b.dough;
        this.cheese = b.cheese;
        this.pepperoni = b.pepperoni;
        this.mushrooms = b.mushrooms;
    }

    @Override
    public String toString() {
        return "Пицца: размер - " + size + ", тесто - " + dough +
               ", сыр=" + cheese + ", пепперони=" + pepperoni +
               ", грибы=" + mushrooms;
    }

    static class Builder {
        private String size = "средняя";
        private String dough = "обычное";
        private boolean cheese;
        private boolean pepperoni;
        private boolean mushrooms;

        Builder size(String s)        { this.size = s; return this; }
        Builder dough(String d)       { this.dough = d; return this; }
        Builder cheese(boolean c)     { this.cheese = c; return this; }
        Builder pepperoni(boolean p)  { this.pepperoni = p; return this; }
        Builder mushrooms(boolean m)  { this.mushrooms = m; return this; }

        Pizza build() { return new Pizza(this); }
    }
}

public class Builder {
    public static void main(String[] args) {
        Pizza pizza = new Pizza.Builder()
                .size("большая")
                .cheese(true)
                .pepperoni(true)
                .build();
        System.out.println(pizza);
    }
}