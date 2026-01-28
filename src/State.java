import java.util.ArrayList;

// states are the string representations of states - they are contained in superpositions
//   so they can be stored in the circuit tree
public class State extends Superposition{
    public String stateString;

    public State() {
        super();
        this.states = new ArrayList<Superposition>();
        this.states.add(this);
    }

    public State(String stateString) {
        super();
        this.stateString = stateString;
        this.states = new ArrayList<Superposition>();
        this.states.add(this);
    }
    // states inherit from superpositions and still have superposition lists, so i thought
    //   it appropriate to make state superposition lists self-referential
    // gate operations either directly mutate state strings or return new superposition states,
    //   so having some data in these state superposition lists is ineffectual


    // in these operate functions, we distinguish between operations that return new superpositions
    //    and operations that alter existing ones
    // an operation that merely alters an existing state will return null, signalling the state to pass itself
    //    back up the tree, instead of whatever new superposition is produced
    // this is done because operations that only affect state will mutate the state strings
    public Superposition operate(Gate gate, int target) {
        ArrayList<Superposition> newSuper = gate.applyGate(this, target);

        if (newSuper != null) {
            return new Superposition(newSuper);
        } else {
            return this;
        }


    }

    public Superposition operate(Gate gate, int target, int control) {
        ArrayList<Superposition> newSuper = gate.applyGate(this, target, control);

        if (newSuper != null) {
            return new Superposition(newSuper);
        } else {
            return this;
        }
    }

    public String toString() {
        return stateString;
    }
}
