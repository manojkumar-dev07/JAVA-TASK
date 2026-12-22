class Travel {
  String name;
    double weight;
    String travelClass;

    Travel(String name) {
        this.name = name;
        weight = 15;
        travelClass = "Economy";
    }
    Travel(String name, double weight) {
        this.name = name;
        this.weight = weight;
        travelClass = "Economy";
    }
    Travel(String name, double weight, String travelClass) {
        this.name = name;
        this.weight = weight;
        this.travelClass = travelClass;
    }
    void calculateFee() {

        double fee = 0;
        if (travelClass.equalsIgnoreCase("Economy")) {
            if (weight > 15) {
                fee = (weight - 15) * 200;
            }
        }
        else if (travelClass.equalsIgnoreCase("Business")) {
            if (weight > 25) {
                fee = (weight - 25) * 100;
            }
        }

        System.out.println(name + ": Rs." + (int) fee);
    }
    public static void main(String[] args) {

        Travel p1 = new Travel("Aruna");
        Travel p2 = new Travel("Achu", 20);
        Travel p3 = new Travel("Malathi", 30, "Business");

        p1.calculateFee();
        p2.calculateFee();
        p3.calculateFee();
    }
}
