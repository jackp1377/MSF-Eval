import java.util.ArrayList;

public class X implements Gate {

    // this function sets the relevant state's string and returns null
    @Override
    public ArrayList<Superposition> applyGate(State state,int target) {

        StringBuilder workable = new StringBuilder(state.stateString);
        if (workable.charAt(target) == 'W') {
            workable.setCharAt(target, 'B');
        } else {
            workable.setCharAt(target, 'W');
        }
        state.stateString = workable.toString();

        return null;
    }


    @Override
    public ArrayList<Superposition> applyGate(State state, int target, int control) {
        System.out.println("X gate input incompatible!");
        return null;
    }
}
