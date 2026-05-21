
package barsees;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Barsees {
    State s = new State();
    int nodeCount = 0;

    public void playGame() {
        s.print();
        boolean m;
        while (true) {
            while (true) {
                System.out.println("************USER************");
                m = getUserMove();
                s.print();
                if (!m)
                    break;
            }
            if (s.how_Win()) {
                System.out.println(" User Wins");
                break;
            }

            else {
                boolean mm;
                while (true) {
                    System.out.println("************Computer************");
                    mm = getComputerMove();
                    s.print();

                    if (!mm) {
                        break;
                    }

                }
                if (s.how_Win()) {
                    System.out.println("Computer Wins");
                    break;
                }

            }
        }
    }

    private boolean allOnBoard() {
        if (s.player_1.get(0).on_Board && s.player_1.get(1).on_Board && s.player_1.get(2).on_Board
                && s.player_1.get(3).on_Board) {
            return true;
        }
        return false;
    }

    private boolean allOutBoard() {
        if (!s.player_1.get(0).on_Board && !s.player_1.get(1).on_Board && !s.player_1.get(2).on_Board
                && !s.player_1.get(3).on_Board) {
            return true;
        }
        return false;
    }

    private boolean getUserMove() {
        Scanner ss = new Scanner(System.in);
        int stone;
        nard n = new nard();
        n = n.s(true);
        char on = 'n';

        if (n.khal) {
            if (allOutBoard()) {
                on = 'o';
            } else if (!allOnBoard()) {
                System.out
                        .println(
                                "Enter o if you want to add new Stone to board or enter n if you want to move your stone");
                while (true) {
                    on = ss.next().charAt(0);
                    if (on == 'o' || on == 'n') {
                        break;
                    }
                }
            }

            if (on == 'o') {
                while (true) {
                    try {
                        System.out.print("Enter Index Of Stone To Add It To The Board : ");
                        stone = ss.nextInt();
                        System.out.println();
                        if (!s.player_1.get(stone - 1).on_Board && (stone > 0) && (stone < 5)) {
                            break;
                        } else {
                            System.out.println("Sorry, Try Again.");
                        }
                    } catch (Exception e) {
                        System.out.println("Sorry, Try Again");
                        ss = new Scanner(System.in);

                    }
                }
                s.player_1.get(stone - 1).on_Board = true;
                s.print();

            } else {
                while (true) {
                    try {
                        System.out.print("Enter Index of Stone to move the khal(1) step: ");
                        stone = ss.nextInt();
                        System.out.println();
                        if ((stone > 0) && (stone < 5) && s.player_1.get(stone - 1).on_Board
                                && s.player_1.get(stone - 1).x + 1 < 85) {
                            Stone moveStone = new Stone(s.player_1.get(stone - 1).x + 1, true);
                            if (s.canMove(moveStone, 4)) {
                                s.move(moveStone, stone - 1);
                            }
                            s.print();
                            break;
                        } else {
                            System.out.println("Sorry, You Can't Move This Stone");

                        }
                    } catch (Exception e) {
                        System.out.print("Sorrry, Try Again.");
                        ss = new Scanner(System.in);

                    }
                }
            }
        }

        Map<Stone, Integer> moves = s.checkMove(n, 2, false);

        if (moves.isEmpty()) {
            System.out.println("Sorry, You Don't Have Any Legal Move.");
            return false;
        } else {
            while (true) {

                try {
                    System.out.printf("Enter Number of Stone to Move " + (n.moving) + " Steps :");
                    stone = ss.nextInt();
                    System.out.println();
                    if ((stone > 0) && (stone < 5) && s.player_1.get(stone - 1).on_Board) {
                        if (s.canMove(new Stone(s.player_1.get(stone - 1).x + n.moving, true), 4)) {
                            Stone moveStone = new Stone(s.player_1.get(stone - 1).x + n.moving, true);
                            s.move(moveStone, stone - 1);

                            break;
                        } else {
                            System.out.println("Invalid Input, Please Try Again!");
                        }

                    }
                } catch (Exception e) {
                    System.out.print("Sorry, Try Again.");
                    ss = new Scanner(System.in);

                }
            }
            if ((n.moving == 6 || n.moving == 12 || n.moving == 25 || n.moving == 10)) {
                return true;
            }
            return false;
        }

    }

    public static void main(String[] args) {
        Barsees b = new Barsees();
        b.playGame();

        // State s = new State();
        // s.print();

        /*
         * List<State> nextStates = s.getNextState();
         * for (State nextState : nextStates) {
         * 
         * nextState.print();
         * }
         */
        // s.solvebfs(s);

    }

    private boolean getComputerMove() {
        nard n = new nard();
        n = n.s(true);
        s.n = n;
        // s = maxMove(s, 4, n).state;
        long startTime = System.nanoTime();

        State_Eval stateEvaluation = Expectiminimax(s, 3, 2, false, 0);
        long endTime = System.nanoTime();
        s = stateEvaluation.state;
        long totalTime = endTime - startTime;

        System.out.println("Time in nano second (second / 1000000000) is : ");
        System.out.print((float) (totalTime));
        System.out.println();
        System.out.println("Nodes Count is : ");
        System.out.print((nodeCount));
        System.out.println();
        System.out.println("evaluation is : ");
        System.out.print((stateEvaluation.evaluation));
        System.out.println();

        nodeCount = 0;
        if ((n.moving == 6 || n.moving == 12 || n.moving == 25 || n.moving == 10)
                && (s.player_1.get(4).on_Board || s.player_1.get(5).on_Board
                        || s.player_1.get(6).on_Board || s.player_1.get(7).on_Board)) {
            return true;
        }
        return false;
    }

    /*
     * private State_Eval maxMove(State b, int depth, nard n) {
     * 
     * if (b.how_Win() || depth == 0) {
     * State_Eval m = new State_Eval(b, b.evaluation(3));
     * return m;
     * }
     * nard newNard = new nard();
     * newNard = newNard.s(false);
     * int maxValue = Integer.MIN_VALUE;
     * 
     * State_Eval bestState = new State_Eval(b, maxValue);
     * 
     * List<State> states = b.getNextState(3, n);
     * for (int i = 0; i < states.size(); i++) {
     * int value;
     * State_Eval state;
     * state = minMove(states.get(i), depth - 1, newNard);
     * value = state.evaluation;
     * if (value > maxValue) {
     * maxValue = value;
     * bestState.state = states.get(i);
     * bestState.evaluation = value;
     * }
     * 
     * }
     * 
     * return bestState;
     * }
     * 
     * private State_Eval minMove(State b, int depth, nard n) {
     * if (b.how_Win() || depth == 0) {
     * State_Eval m = new State_Eval(b, b.evaluation(2));
     * return m;
     * }
     * nard newNard = new nard();
     * newNard = newNard.s(false);
     * int minValue = Integer.MAX_VALUE;
     * 
     * State_Eval bestState = new State_Eval(b, minValue);
     * 
     * List<State> states = b.getNextState(2, n);
     * for (int i = 0; i < states.size(); i++) {
     * int value;
     * State_Eval state;
     * state = maxMove(states.get(i), depth - 1, newNard);
     * value = state.evaluation;
     * if (value < minValue) {
     * minValue = value;
     * bestState.state = states.get(i);
     * bestState.evaluation = value;
     * }
     * 
     * }
     * 
     * return bestState;
     * }
     */

    private State_Eval Expectiminimax(State b, int depth, int turn, boolean is_max_previous, int oneTurnDepth) {

        if (b.how_Win() || depth == 0 || oneTurnDepth == 3) {
            double evaluation = b.evaluate();
            State_Eval m = new State_Eval(b, evaluation);
            return m;
        }
        nodeCount++;
        switch (turn) {
            case 1: {

                double totalValue = 0.0;

                List<State> allStates = b.allNardOfState();

                for (int i = 0; i < allStates.size(); i++) {
                    double value;
                    State_Eval statEval = new State_Eval();
                    if (is_max_previous) {
                        statEval = Expectiminimax(allStates.get(i), depth, 3, false, oneTurnDepth);
                    } else {
                        statEval = Expectiminimax(allStates.get(i), depth, 2, false, oneTurnDepth);

                    }

                    value = statEval.getEval() * allStates.get(i).n.chance;

                    totalValue += value;

                }
                State_Eval totalState = new State_Eval(b, totalValue);

                return totalState;

            }

            case 2: {
                double maxValue = (double) Integer.MIN_VALUE;

                State_Eval maxBestState = new State_Eval(b, maxValue);

                boolean minToGo = true;
                List<State> maxStates = b.getNextState(3);

                if ((b.n.moving == 6 || b.n.moving == 12
                        || b.n.moving == 25 || b.n.moving == 10)
                        && (b.player_1.get(4).on_Board || b.player_1.get(5).on_Board
                                || b.player_1.get(6).on_Board
                                || b.player_1.get(7).on_Board)) {
                    minToGo = false;
                }
                for (int i = 0; i < maxStates.size(); i++) {
                    double value;
                    State_Eval maxStatEval;

                    if (!minToGo) {

                        maxStatEval = Expectiminimax(maxStates.get(i), depth, 1, false, oneTurnDepth + 1);
                    }

                    else {
                        maxStatEval = Expectiminimax(maxStates.get(i), depth - 1, 1, true, oneTurnDepth);

                    }
                    value = maxStatEval.getEval();
                    if (value > maxValue) {
                        maxValue = value;
                        maxBestState.state = maxStates.get(i);
                        maxBestState.setEval(value);
                    }

                }

                return maxBestState;
            }
            case 3: {
                double minValue = (double) Integer.MAX_VALUE;

                State_Eval minBestState = new State_Eval(b, minValue);
                boolean maxToGo = true;
                List<State> minStates = b.getNextState(2);

                if ((b.n.moving == 6 || b.n.moving == 12
                        || b.n.moving == 25 || b.n.moving == 10)
                        && (b.player_1.get(0).on_Board || b.player_1.get(1).on_Board
                                || b.player_1.get(2).on_Board
                                || b.player_1.get(3).on_Board)) {
                    maxToGo = false;
                }
                for (int i = 0; i < minStates.size(); i++) {
                    double value;
                    State_Eval minStatEval;
                    if (!maxToGo) {
                        minStatEval = Expectiminimax(minStates.get(i), depth, 1, true, oneTurnDepth + 1);

                    } else {
                        minStatEval = Expectiminimax(minStates.get(i), depth - 1, 1, false, oneTurnDepth);

                    }
                    value = minStatEval.getEval();
                    if (value < minValue) {
                        minValue = value;
                        minBestState.state = minStates.get(i);
                        minBestState.setEval(value);
                    }

                }

                return minBestState;
            }

            default:
                break;
        }
        return new State_Eval(b, 0.0);
    }

    class State_Eval {
        State state;
        double evaluation = 0.0;

        public State_Eval() {
            state = null;
            evaluation = 0.0;
        }

        public State_Eval(State state, double evaluation) {
            this.state = state;
            this.evaluation = evaluation;
        }

        public State getState() {
            return state;
        }

        public void setState(State state) {
            this.state = state;
        }

        public Double getEval() {
            return evaluation;
        }

        public void setEval(double evaluation) {
            this.evaluation = evaluation;
        }
    }

}
