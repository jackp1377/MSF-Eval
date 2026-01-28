import java.util.ArrayList;

public class Hadamard implements Gate {
    @Override
    public ArrayList<Superposition> applyGate(State s, int target) {
        ArrayList<Superposition> result = new ArrayList<>();

        State ns1 = new State();
        State ns2 = new State();
        StringBuilder string1 = new StringBuilder(s.stateString);
        StringBuilder string2 = new StringBuilder(s.stateString);
        char c = string1.charAt(target);

        if (c == 'W') {
            string1.setCharAt(target, 'W');
            string2.setCharAt(target, 'B');
        } else {
            string1.setCharAt(target, 'W');
            string2.setCharAt(target, 'b');
        }

        ns1.stateString = string1.toString();
        ns2.stateString = string2.toString();

        result.add(ns1);
        result.add(ns2);

        return result;
    }

    @Override
    public ArrayList<Superposition> applyGate(State s, int target, int control) {
        return null;
    }
}
