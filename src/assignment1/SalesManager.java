package assignment1;

public class SalesManager extends User { 
    private int approvalLevel; 

    public SalesManager(int id, String name, String role, String email, int 
approvalLevel) { 
        super(id, name, role, email); 
        this.approvalLevel = approvalLevel; 
    } 

    public void approveLead(Lead l) { 
        System.out.println("Lead " + l.getLeadId() + " approved by " + getName()); 
    } 

    @Override 
    public void displayInfo() { 
        System.out.println("Sales Manager: " + getName() + " | Approval Level: " + 
approvalLevel); 
    } 

    public void changeApprovalLevel(int newLevel) { 
        this.approvalLevel = newLevel; 
        System.out.println("Approval level updated for " + getName()); 
    }
}
