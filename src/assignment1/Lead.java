package assignment1;

public class Lead { 
    private int leadId; 
    private String company; 
    private String contactPerson; 
    private String status; 
    private int score; 
    private int ownerId; 

    public Lead(int leadId, String company, String contactPerson, String status, int 
score, int ownerId) { 
        this.leadId = leadId; 
        this.company = company; 
        this.contactPerson = contactPerson; 
        this.status = status; 
        this.score = score; 
        this.ownerId = ownerId; 
    } 

    public int getLeadId() {  
     return leadId;  
    } 
    public String getCompany() {  
     return company;   
    } 
    public String getContactPerson() {  
     return contactPerson;  
    } 
    public String getStatus() {  
     return status;  
    } 
    public int getScore() {  
     return score;  
    } 
    public int getOwnerId() {  
     return ownerId;  
    } 

    public void setStatus(String status) {  
     this.status = status;  
    } 

    public void updateScore(int newScore) { 
        this.score = newScore; 
        System.out.println("Score updated for lead " + leadId); 
    } 

    @Override 
    public String toString() { 
        return "Lead ID: " + leadId + ", Company: " + company + ", Contact: " + 
contactPerson + 
                ", Status: " + status + ", Score: " + score + ", OwnerID: " + ownerId; 
    } 
}
