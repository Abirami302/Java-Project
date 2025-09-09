package assignment1;

public class CRMManager { 
    private User[] users; 
    private Lead[] leads; 
    private Customer[] customers; 
                                                                                                                                                           
    private int userCount; 
    private int leadCount; 
    private int customerCount; 

    public CRMManager() { 
        users = new User[10]; 
        leads = new Lead[20]; 
        customers = new Customer[20]; 
        userCount = 0; 
        leadCount = 0; 
        customerCount = 0; 
    } 

    public void addUser(User u) { 
        if (userCount < users.length) { 
            users[userCount++] = u; 
        } 
    } 

    public void addLead(Lead l) { 
        if (leadCount < leads.length) { 
            leads[leadCount++] = l; 
        } 
    } 

    public void convertLead(int leadId) { 
        for (int i = 0; i < leadCount; i++) { 
            if (leads[i].getLeadId() == leadId) { 
                                                                                                                                                           
                Customer c = new Customer(leadId, leads[i].getCompany(), 
leads[i].getContactPerson()); 
                customers[customerCount++] = c; 

                for (int j = i; j < leadCount - 1; j++) { 
                    leads[j] = leads[j + 1]; 
                } 
                leadCount--; 
                System.out.println("Lead " + leadId + " converted to Customer."); 
                return; 
            } 
        } 
        System.out.println("Lead not found!"); 
    } 

    public Lead search(String company) { 
        for (int i = 0; i < leadCount; i++) { 
            if (leads[i].getCompany().equalsIgnoreCase(company)) { 
                return leads[i]; 
            } 
        } 
        return null; 
    } 

    public Lead search(int score) { 
        for (int i = 0; i < leadCount; i++) { 
            if (leads[i].getScore() == score) { 
                return leads[i]; 
                                                                                                                                                           
            } 
        } 
        return null; 
    } 

    public void listByStatus(String status) { 
        for (int i = 0; i < leadCount; i++) { 
            if (leads[i].getStatus().equalsIgnoreCase(status)) { 
                System.out.println(leads[i]); 
            } 
        } 
    } 

    public void addContractToCustomer(int customerIndex, String contract) { 
        if (customerIndex >= 0 && customerIndex < customerCount) { 
            customers[customerIndex].addContract(contract); 
        } 
    } 

    public void generateReport() { 
        System.out.println("===== CRM REPORT ====="); 
        System.out.println("Total Leads: " + leadCount); 
        System.out.println("Total Customers: " + customerCount); 

        for (int i = 0; i < userCount; i++) { 
            int count = 0; 
            for (int j = 0; j < leadCount; j++) { 
                if (leads[j].getOwnerId() == users[i].getId()) { 
                                                                                                                                                       
                    count++; 
                } 
            } 
            System.out.println("User " + users[i].getName() + " owns " + count + " lead(s)."); 
        } 

        System.out.println("Converted Customers:"); 
        for (int i = 0; i < customerCount; i++) { 
            System.out.println(customers[i]); 
        } 
    } 
} 
