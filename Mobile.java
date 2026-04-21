public class Mobile extends Gadget {
    private int credit;

    public Mobile(String model, double price, int weight, String size, int credit) {
        super(model, price, weight, size);
        this.credit = credit;
    }

    public int getCredit() { return credit; }

    public String addCredit(int amount) {
        if (amount > 0) {
            credit += amount;
            return "Credit added. New balance: " + credit;
        } else {
            return "Enter a positive credit amount.";
        }
    }

    public String makeCall(String number, int duration) {
        if (duration <= credit) {
            credit -= duration;
            return "Calling " + number + " for " + duration + " mins. Remaining credit: " + credit;
        } else {
            return "Not enough credit.";
        }
    }

    @Override
    public String display() {
        return super.display() + ", Credit: " + credit;
    }
}