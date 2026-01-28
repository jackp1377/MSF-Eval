import java.util.ArrayList;

// superpositions contain states or other superpositions - intent is to form a sort of tree
public class Superposition {
    public ArrayList<Superposition> states = null;

    public Superposition() {}

    public Superposition(ArrayList<Superposition> states) {
        this.states = states;
    }

    public Superposition operate(Gate gate, int target) {
        ArrayList<Superposition> newStates = new ArrayList<>();
        for (Superposition s : states) {
            newStates.add(s.operate(gate, target));
        }
//        states = newStates;
        return new Superposition(newStates);
    }

    public Superposition operate(Gate gate, int target, int control) {
        ArrayList<Superposition> newStates = new ArrayList<>();
        for (Superposition s : states) {
            newStates.add(s.operate(gate, target, control));
        }
//        states = newStates;
        return new Superposition(newStates);
    }

    public String toString() {
        String s = "";
        s += "{";
        for (int i = 0; i < states.size(); i++) {
            s += states.get(i).toString();
            if (i != states.size() - 1) {
                s += ", ";
            }
        }
        s += "}";
        return s;
    }
}
