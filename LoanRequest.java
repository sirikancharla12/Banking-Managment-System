public class LoanRequest {
    int customerId;
    double amount;
    String status;

    public LoanRequest(int customerId,double amount,String status){
this.amount=amount;
this.customerId=customerId;
this.status="Pending";
    }

}
