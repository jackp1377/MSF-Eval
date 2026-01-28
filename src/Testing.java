import org.w3c.dom.ls.LSOutput;

import javax.crypto.spec.PSource;
import java.util.ArrayList;

public class Testing {

    public static void main(String[] args) {
        // first tests - hadamard and X
        Circuit c = new Circuit();
        State s1 = new State("WWW");
        Gate xGate = new X();
        Gate hGate = new Hadamard();
        Gate CNotGate = new CNot();
        c.AddSuperposition(s1);
        c.operate(hGate, 1);
        System.out.println(c.toString());
        c.operate(xGate, 2);
        System.out.println(c.toString());
        c.operate(hGate, 0);
        System.out.println(c.toString());
        c.operate(hGate, 1);
        System.out.println(c.toString());

        // testing CNot
        Circuit c2 = new Circuit();
        State s2 = new State("WBB");
        c2.AddSuperposition(s2);
        c2.operate(CNotGate, 1, 2);
        System.out.println(c2.toString());

        // basic entanglement
        Circuit c3 = new Circuit();
        State s3 = new State("WW");
        c3.AddSuperposition(s3);
        c3.operate(hGate, 0);
        c3.operate(CNotGate, 1, 0);
        System.out.println(c3.toString());

        // entangling more
        Circuit c4 = new Circuit();
        State s4 = new State("WWW");
        c4.AddSuperposition(s4);
        c4.operate(hGate, 0);
        c4.operate(CNotGate, 1, 0);
        c4.operate(CNotGate, 2, 0);
        System.out.println(c4.toString());
    }
}
