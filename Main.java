public class Main {

    public static void main(String[] args) {

        PriorityCalculator calculator =
                new PriorityCalculator();

        Priority priority =
                calculator.determinePriority(
                        Impact.HIGH,
                        Urgency.MEDIUM);

        System.out.println(priority);
    }
}