public class PriorityCalculator {

    
    public Priority determinePriority(
            Impact impact,
            Urgency urgency) {

    if (impact == Impact.HIGH
            && urgency == Urgency.HIGH) {
        return Priority.CRITICAL;
    }

    if (impact == Impact.HIGH
            || urgency == Urgency.HIGH) {
        return Priority.HIGH;
    }

    if (impact == Impact.MEDIUM
            || urgency == Urgency.MEDIUM) {
        return Priority.MEDIUM;
    }

    return Priority.LOW;
}

}