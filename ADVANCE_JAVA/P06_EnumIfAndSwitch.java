package ADVANCE_JAVA;

/**
 * 6. ENUM WITH IF AND SWITCH (5 Examples: Easy to Hard)
 */

enum TrafficSignal {
    RED, YELLOW, GREEN
}

enum OrderStage {
    PLACED, PACKED, SHIPPED, DELIVERED, CANCELLED
}

enum PlanTier {
    FREE, BASIC, PRO, ENTERPRISE
}

enum ShippingType {
    STANDARD, EXPRESS, OVERNIGHT
}

enum TicketStatus {
    OPEN, IN_PROGRESS, RESOLVED, CLOSED
}

public class P06_EnumIfAndSwitch {

    // Ex5 helper: State transition using switch + if
    static TicketStatus nextStatus(TicketStatus current, boolean issueFixed) {
        return switch (current) {
            case OPEN -> TicketStatus.IN_PROGRESS;
            case IN_PROGRESS -> issueFixed ? TicketStatus.RESOLVED : TicketStatus.IN_PROGRESS;
            case RESOLVED -> TicketStatus.CLOSED;
            case CLOSED -> TicketStatus.CLOSED;
        };
    }

    public static void main(String[] args) {
        // Ex1 (Easy): Enum with if / else-if
        TrafficSignal signal = TrafficSignal.YELLOW;
        if (signal == TrafficSignal.RED) {
            System.out.println("Ex1: Stop!");
        } else if (signal == TrafficSignal.YELLOW) {
            System.out.println("Ex1: Slow down / Ready!");
        } else {
            System.out.println("Ex1: Go!");
        }

        // Ex2 (Easy): Enum with classic switch statement
        OrderStage stage = OrderStage.SHIPPED;
        switch (stage) {
            case PLACED:
                System.out.println("Ex2: Order received.");
                break;
            case PACKED:
                System.out.println("Ex2: Ready for pickup.");
                break;
            case SHIPPED:
                System.out.println("Ex2: On the way!");
                break;
            case DELIVERED:
                System.out.println("Ex2: Delivered to customer.");
                break;
            default:
                System.out.println("Ex2: Order cancelled.");
        }

        // Ex3 (Medium): Modern switch expression returning a value
        PlanTier tier = PlanTier.PRO;
        int maxUsers = switch (tier) {
            case FREE -> 1;
            case BASIC -> 5;
            case PRO -> 25;
            case ENTERPRISE -> 500;
        };
        System.out.println("Ex3: " + tier + " allows up to " + maxUsers + " users.");

        // Ex4 (Medium): Combining switch with if-else business rules
        ShippingType shipping = ShippingType.EXPRESS;
        double weightKg = 12.0;
        double cost = switch (shipping) {
            case STANDARD -> (weightKg > 10) ? 15.0 : 5.0;
            case EXPRESS -> (weightKg > 10) ? 30.0 : 12.0;
            case OVERNIGHT -> 45.0;
        };
        System.out.println("Ex4: Shipping (" + shipping + ", " + weightKg + "kg) = $" + cost);

        // Ex5 (Hard): Workflow State Machine using enum switch + if
        TicketStatus ticket = TicketStatus.OPEN;
        ticket = nextStatus(ticket, false); // OPEN -> IN_PROGRESS
        ticket = nextStatus(ticket, true);  // IN_PROGRESS -> RESOLVED
        System.out.println("Ex5: Ticket transitioned to -> " + ticket);
    }
}
