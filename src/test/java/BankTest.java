import org.junit.Test;
import tdd.BankAccount;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class BankTest {
    @Test
    public void testDeposite(){
        BankAccount account = new BankAccount(100);
        account.deposite(50);
        assertEquals(150,account.getBalance());
    }

    @Test
    public void testWithdrawSuccess() throws IllegalAccessException {
        BankAccount account=new BankAccount(100);
        account.withdraw(50);
        assertEquals(50,account.getBalance());
    }

    @Test
    public void testWithdrawInsufficientFunds(){
        BankAccount account=new BankAccount(100);
        assertThrows(IllegalArgumentException.class,()-> account.withdraw(178));
    }

}
