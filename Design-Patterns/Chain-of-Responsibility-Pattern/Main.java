class ExpenseRequest {
    private final String description;
    private final double amount;

    public ExpenseRequest(String description, double amount) {
        this.description = description;
        this.amount = amount;
    }

    public String getDescription() { return description; }
    public double getAmount() { return amount; }
}

abstract class Approver {
    private Approver next;

    public Approver setNext(Approver next) {
        this.next = next;
        return next; // returning next allows fluent chaining
    }

    public void handle(ExpenseRequest request) {
        if (canApprove(request)) {
            approve(request);
        } else if (next != null) {
            next.handle(request);   // pass it along the chain
        } else {
            System.out.println("No one can approve: " + request.getDescription()
                    + " ($" + request.getAmount() + ")");
        }
    }

    protected abstract boolean canApprove(ExpenseRequest request);
    protected abstract void approve(ExpenseRequest request);
}

class Manager extends Approver {
    protected boolean canApprove(ExpenseRequest r) { return r.getAmount() <= 1_000; }
    protected void approve(ExpenseRequest r) {
        System.out.println("Manager approved: " + r.getDescription() + " ($" + r.getAmount() + ")");
    }
}

class Director extends Approver {
    protected boolean canApprove(ExpenseRequest r) { return r.getAmount() <= 10_000; }
    protected void approve(ExpenseRequest r) {
        System.out.println("Director approved: " + r.getDescription() + " ($" + r.getAmount() + ")");
    }
}

class CEO extends Approver {
    protected boolean canApprove(ExpenseRequest r) { return r.getAmount() <= 100_000; }
    protected void approve(ExpenseRequest r) {
        System.out.println("CEO approved: " + r.getDescription() + " ($" + r.getAmount() + ")");
    }
}

public class Main {
    public static void main(String[] args) {
        Approver manager = new Manager();
        manager.setNext(new Director()).setNext(new CEO());

        manager.handle(new ExpenseRequest("Team lunch", 250));
        manager.handle(new ExpenseRequest("New laptops", 6_500));
        manager.handle(new ExpenseRequest("Office renovation", 75_000));
        manager.handle(new ExpenseRequest("Company jet", 5_000_000));
    }
}