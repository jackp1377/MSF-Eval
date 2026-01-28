import java.util.ArrayList;

//Circuit objects are top-level - requests to superpositions are handed down from the circuit
public class Circuit {


    public ArrayList<Superposition> superpositions = new ArrayList<>();

    public Circuit() {
        superpositions = new ArrayList<>();
    }

    public String toString() {
        String string = "";
        for (Superposition s: superpositions) {
            string += s.toString();
        }
        return string;
    }

    public void operate(Gate gate, int target) {
        ArrayList<Superposition> newSuperpositions = new ArrayList<>();
        for (Superposition s: superpositions) {
            newSuperpositions.add(s.operate(gate, target));
        }
        superpositions = newSuperpositions;
    }

    public void operate(Gate gate, int target, int control) {
        ArrayList<Superposition> newSuperpositions = new ArrayList<>();
        for (Superposition s: superpositions) {
            newSuperpositions.add(s.operate(gate, target, control));
        }
        superpositions = newSuperpositions;
    }

    public void AddSuperposition(Superposition s) {
        superpositions.add(s);
    }

}
