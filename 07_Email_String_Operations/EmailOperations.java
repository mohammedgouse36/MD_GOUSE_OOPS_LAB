import java.util.Scanner;
public class EmailOperations {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter email address: "); String email=sc.nextLine();
        String validDomain="bmsce.ac.in";
        int at=email.indexOf('@');
        String username=(at >= 0) ? email.substring(0,at) : "";
        String domain=(at >= 0 && at < email.length()-1) ? email.substring(at+1) : "";
        System.out.println("Length: " + email.length());
        System.out.println("Username: " + username);
        System.out.println("Domain: " + domain);
        System.out.println("Belongs to BMSCE: " + domain.equalsIgnoreCase(validDomain));
        System.out.println("Lowercase: " + email.toLowerCase());
        System.out.println("Starts with '" + username + "': " + email.startsWith(username));
        System.out.println("Ends with '" + validDomain + "': " + email.toLowerCase().endsWith(validDomain));
        System.out.println("Replace @ with [at]: " + email.replace("@", "[at]"));
        System.out.println("Contains '@': " + email.contains("@"));
        System.out.println("Trimmed: '" + email.trim() + "'");
        sc.close();
    }
}
