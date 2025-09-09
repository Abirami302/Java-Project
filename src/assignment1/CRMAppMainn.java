package assignment1;

public class CRMAppMainn {
    public static void main(String[] args) {
        CRMManager crm = new CRMManager();

        User u1 = new User(1, "Abirami", "Executive", "abirami@crm.com");
        SalesManager sm1 = new SalesManager(2, "Alice", "Sales Manager", "alice@crm.com", 2);
        crm.addUser(u1);
        crm.addUser(sm1);

        Lead l1 = new Lead(101, "ABC Corp", "Kondaiyan", "New", 80, 1);
        Lead l2 = new Lead(102, "XYZ Ltd", "Subadevi", "In Progress", 70, 2);
        crm.addLead(l1);
        crm.addLead(l2);

        Lead foundByCompany = crm.search("ABC Corp");
        if(foundByCompany != null) {
            System.out.println("\nSearching Lead by Company: ABC Corp");
            System.out.println(foundByCompany);
        }

        crm.convertLead(101);

        crm.addContractToCustomer(0, "Initial Contract");

        Lead foundByScore = crm.search(70);
        if(foundByScore != null) {
            System.out.println("\nSearching Lead by Score: 70");
            System.out.println(foundByScore);
        }
    }
}
