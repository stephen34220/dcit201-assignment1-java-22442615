//Dankwah Stephen Offei
// 22442615
// Question 1: Encapsulation
public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;

    MoMoWallet(String ownerName, String phoneNumber, String pin) {
        this.ownerName = ownerName;
        this.pin = pin;
        this.balance = 0.0;
        if (pin.length() != 4) {
            throw new IllegalArgumentException("PIN must be 4 digits long.");
        }
        if (phoneNumber != null && phoneNumber.length() == 10 && phoneNumber.startsWith("0") && phoneNumber.matches("\\d+")) {
            this.phoneNumber = phoneNumber;
        } else {
            throw new IllegalArgumentException("Phone number must be 10 digits and start with 0.");
        }

    }
    public boolean deposit(double amount){
        if (amount <= 0){
            return false;
        }
        else{
            this.balance += amount;
            this.transactionCount++;
            return true;
        }
        
    }
    public boolean withdraw(double amount,String pin){
        if(this.pin != pin){
            return false;
        }
        else if(amount<=0){
            return false;
        }
        else if(amount > this.balance){
            return false;
        }
    else if(this.withdrawnToday + amount > DAILY_LIMIT){
            return false;
        }
        else{
            this.balance -= amount;
            this.withdrawnToday += amount;
            this.transactionCount++;
            return true;
        }
    }
    public boolean transfer(MoMoWallet to, double amount, String pin) {
    if (to == null || to == this) {
        return false;
    }
    if (!this.withdraw(amount, pin)) {
        return false;
    }
    to.deposit(amount);
    this.transactionCount++;
    return true;
    }
    public boolean changePin(String oldpin, String newpin){
        if(!this.pin.equals(oldpin)){
            return false;
        }
        else if(newpin.length() != 4){
            return false;
        }
        else{
            this.pin = newpin;
            return true;
        }
    }
    public String getOwnerName() {
            return ownerName;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public double getBalance() {
        return balance;
    }
    public int getTransactionCount() {
        return transactionCount;
    }
    public String getMaskedPhoneNumber() {
        return "0" + phoneNumber.substring(1, 3) + "****" + phoneNumber.substring(7, 10);
    }
    @Override
    public String toString() {
        return ownerName + " (" + getMaskedPhoneNumber() + "): " + balance;
    }
}