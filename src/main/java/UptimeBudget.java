import java.math.BigDecimal;

public class UptimeBudget {
    static long allowedSeconds(String percent, int days) {
        if (!percent.matches("[0-9]+([.][0-9]+)?") || days < 1) {
            throw new IllegalArgumentException();
        }
        BigDecimal unavailable = BigDecimal.valueOf(100).subtract(new BigDecimal(percent));
        if (unavailable.signum() < 0) {
            throw new IllegalArgumentException();
        }
        return unavailable.movePointLeft(2).multiply(BigDecimal.valueOf(days * 86400L)).longValue();
    }

    public static void main(String[] args) {
        try {
            if (args.length != 2) {
                throw new IllegalArgumentException();
            }
            long seconds = allowedSeconds(args[0], Integer.parseInt(args[1]));
            System.out.printf("Allowed downtime: %d h %d min %d s%n",
                    seconds / 3600, seconds / 60 % 60, seconds % 60);
        } catch (IllegalArgumentException e) {
            System.err.println("Usage: java -jar uptime-budget.jar <uptime 0-100> <positive days>");
            System.exit(1);
        }
    }
}
