import java.util.ArrayList;

public class CNot implements Gate {
    @Override
    public ArrayList<Superposition> applyGate(State s, int target) {
        System.out.println("CNot wrong path!");
        return null;
    }

    @Override
    public ArrayList<Superposition> applyGate(State s, int target, int control) {
        StringBuilder str = new StringBuilder(s.stateString);
        char targetChar = str.charAt(target);
        char controlChar = str.charAt(control);
        if (controlChar == 'W') {
            return null;
        } else {
            if (targetChar == 'W') {
                str.setCharAt(target, 'B');
            } else {
                str.setCharAt(target, 'W');
            }
        }
        s.stateString = str.toString();
        return null;
    }
}
