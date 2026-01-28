import java.util.ArrayList;

public interface Gate {
    ArrayList<Superposition> newSuperpositions = new ArrayList<>();


    public ArrayList<Superposition> applyGate(State s, int target);

    public ArrayList<Superposition> applyGate(State s, int target, int control);
}
