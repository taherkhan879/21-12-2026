class Transaction {
    
    /**
     * Create variables named transactionId,
     * accountType, operation, and amount.
     */
     public String transactionId;
     public String  accountType;
     public  String operation;
     public double amount;
     

 
    /**
     * Create a parameterized constructor that accepts
     * transactionId, accountType, operation, and amount,
     * and initializes them into the variables.
     */
public Transaction(String transactionId,String accountType,String operation,double amount){
  this.transactionId=transactionId;
  this.accountType=accountType;
  this.operation=operation;
  this.amount=amount;
}
    /**
     * Create the printReport method, which will print the output.
     */
     public void printReport(){
         System.out.println("Transaction: "+transactionId);
         System.out.println("Account Type: "+accountType);
         System.out.println("Operation: "+operation);
         System.out.printf("Amount: %.2f%n",amount);
        
     }
}

class TransactionChargeProcessor extends Transaction {
public  TransactionChargeProcessor(String transactionId,String accountType,String operation,double amount){
  super(transactionId,accountType,operation,amount);
}
    /**
     * Create a parameterized constructor and call the superclass constructor from it.
     */
     


    /**
     * Override the method and print the output with proper validations as per the
     * question requirement.
     */
     @Override

    public void printReport(){
        super.printReport();
        double charges=0;
        if(accountType.equals("Savings")&& operation.equals("Deposit")){
            charges=amount*5/100;
            System.out.printf("Bonus Interest Applied: %.2f%n",charges);
        }else if(accountType.equals("Current")&& operation.equals("Withdrawal")){
            charges=amount*2/100;
            System.out.printf("Service Charge: %.2f%n",charges);
        }else{
              System.out.println("No extra charges.");
        }
            
        }
    
}
