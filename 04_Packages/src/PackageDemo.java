import transaction.Transaction;
import reports.Report;
public class PackageDemo {
    public static void main(String[] args) {
        Transaction t=new Transaction(); Report r=new Report();
        t.process(1500.00); r.generate();
    }
}
