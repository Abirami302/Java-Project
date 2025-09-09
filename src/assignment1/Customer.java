package assignment1;

public class Customer { 
    private int customerId; 
    private String company; 
    private String primaryContact; 
    private String[] contracts; 
    private int contractCount; 

    public Customer(int customerId, String company, String primaryContact) { 
        this.customerId = customerId; 
        this.company = company; 
        this.primaryContact = primaryContact; 
        this.contracts = new String[10]; 
        this.contractCount = 0; 
    } 

    public void addContract(String contract) { 
        if (contractCount < contracts.length) { 
            contracts[contractCount++] = contract; 
        } 
    }  
    public void showContracts() { 
        System.out.print("Contracts for " + company + ": "); 
        for (int i = 0; i < contractCount; i++) { 
            System.out.print(contracts[i] + " "); 
        } 
        System.out.println(); 
    } 

    @Override 
    public String toString() { 
        String allContracts = ""; 
        for (int i = 0; i < contractCount; i++) { 
            allContracts += contracts[i] + " "; 
        } 
        return "Customer ID: " + customerId + ", Company: " + company + 
                ", Contact: " + primaryContact + ", Contracts: " + allContracts; 
    } 
}