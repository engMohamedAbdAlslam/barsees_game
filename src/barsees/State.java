package barsees;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class State {

    List<Stone> player_1 = new LinkedList();

    int counter = 2;

    nard n = new nard();

    public State() {
        player_1.add(new Stone(1, false));
        player_1.add(new Stone(1, false));
        player_1.add(new Stone(1, false));
        player_1.add(new Stone(1, false));
        player_1.add(new Stone(1, false));
        player_1.add(new Stone(1, false));
        player_1.add(new Stone(1, false));
        player_1.add(new Stone(1, false));
    }

    public void print() {
        for (int i = 0; i < 4; i++) {
            System.out.print(" player 1 stone [" + (i + 1) + "] = ");
            if (player_1.get(i).on_Board) {
                System.out.println(player_1.get(i).x);
            } else {
                System.out.println("Not on the board");

            }

        }
        System.out.println("_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _");
        System.out.println("_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _");
        for (int i = 4; i < 8; i++) {
            System.out.print(" player 2 stone [" + (i - 3) + "] = ");

            if (player_1.get(i).on_Board) {
                System.out.println(getNew_x(player_1.get(i)));
            } else {
                System.out.println("Not on the board");
            }
        }
        System.out.println("_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _");
        System.out.println("_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _");
    }

    public boolean how_Win() {

        if (player_1.get(0).x == 84 && player_1.get(1).x == 84 && player_1.get(2).x == 84 && player_1.get(3).x == 84)
            return true;
        if (player_1.get(4).x == 84 && player_1.get(5).x == 84 && player_1.get(6).x == 84 && player_1.get(7).x == 84)
            return true;
        return false;
    }

    public int getNew_x(Stone stone) {
        if (stone.x >= 1 && stone.x <= 7)
            return -stone.x;
        if (stone.x >= 8 && stone.x <= 41)
            return stone.x + 34;
        if (stone.x >= 42 && stone.x <= 76)
            return stone.x - 34;
        return -stone.x;
    }

    public boolean canMove(Stone s, int turn) {
        boolean isProtected = false;
        if (turn == 4) {

            if (s.x == getNew_x(player_1.get(4))) {
                isProtected = is_protected(player_1.get(4), 4);
            } else if (s.x == getNew_x(player_1.get(5))) {
                isProtected = is_protected(player_1.get(5), 5);
            } else if (s.x == getNew_x(player_1.get(6))) {
                isProtected = is_protected(player_1.get(6), 6);
            } else if (s.x == getNew_x(player_1.get(7))) {
                isProtected = is_protected(player_1.get(7), 7);
            }
            return s.x < 85 && s.on_Board && !isProtected;

        }
        if (getNew_x(s) == player_1.get(0).x) {
            isProtected = is_protected(player_1.get(0), 0);
        } else if (getNew_x(s) == player_1.get(1).x) {
            isProtected = is_protected(player_1.get(1), 1);
        } else if (getNew_x(s) == player_1.get(2).x) {
            isProtected = is_protected(player_1.get(2), 2);
        } else if (getNew_x(s) == player_1.get(3).x) {
            isProtected = is_protected(player_1.get(3), 3);
        }
        return s.x < 85 && s.on_Board && !isProtected;

    }

    Map<Stone, Integer> checkMove(nard n, int num, boolean khal_step) {
        int i, x, nn;
        Map<Stone, Integer> moves = new HashMap();
        if (num != 1) {
            if (num == 2) {
                // System.out.println("player 1 turn");
                i = 0;
                nn = 4;
            } else {
                // System.out.println("player 2 turn");
                i = 4;
                nn = 8;
            }
            for (x = i; x < nn; x++) {
                if (khal_step) {
                    if (player_1.get(x).on_Board) {
                        if (canMove(new Stone(player_1.get(x).x + 1, true), nn)) {
                            Stone newStone = new Stone(player_1.get(x).x + 1, true);
                            moves.put(newStone, x);
                        }
                    } else {
                        Stone newStone = new Stone(player_1.get(x).x, true);
                        moves.put(newStone, x);
                    }
                } else {
                    if (player_1.get(x).on_Board) {
                        if (canMove(new Stone(player_1.get(x).x + n.moving, true), nn)) {
                            Stone newStone = new Stone(player_1.get(x).x + n.moving, true);
                            moves.put(newStone, x);
                        }
                    }
                }

            }
        }
        return moves;
    }

    public boolean is_protected(Stone s, int i) {
        if (i == 0 || i == 1 || i == 2 || i == 3) {
            if (s.x == 23 || s.x == 27 || s.x == 40 || s.x == 44 || s.x == 57 || s.x == 61 || s.x == 74) {
                return true;
            }

            for (int j = 0; j < 4; j++) {
                if (j == i) {
                    continue;
                }
                if (s.x == player_1.get(j).x) {
                    return true;
                }
            }

        } else {
            if (getNew_x(s) == 23 || getNew_x(s) == 27 || getNew_x(s) == 40 || getNew_x(s) == 44 || getNew_x(s) == 57
                    || getNew_x(s) == 61 || getNew_x(s) == 74) {
                return true;
            }

            for (int j = 0; j < 4; j++) {
                if (j == i) {
                    continue;
                }
                if (s.x == player_1.get(j).x) {
                    return true;
                }
            }
        }
        return false;
    }

    public void move(Stone s, int i) {
        if (i == 4 || i == 5 || i == 6 || i == 7) {

            if ((getNew_x(s) == player_1.get(0).x) && !is_protected(player_1.get(0), 0)) {
                player_1.get(0).x = 1;
                player_1.get(0).on_Board = false;
            } else if ((getNew_x(s) == player_1.get(1).x) && !is_protected(player_1.get(1), 1)) {
                player_1.get(1).x = 1;
                player_1.get(1).on_Board = false;
            } else if ((getNew_x(s) == player_1.get(2).x) && !is_protected(player_1.get(2), 2)) {
                player_1.get(2).x = 1;
                player_1.get(2).on_Board = false;
            } else if ((getNew_x(s) == player_1.get(3).x) && !is_protected(player_1.get(3), 3)) {
                player_1.get(3).x = 1;
                player_1.get(3).on_Board = false;
            }
        } else {
            if ((getNew_x(player_1.get(4)) == s.x) && !is_protected(player_1.get(4), 4)) {
                player_1.get(4).x = 1;
                player_1.get(4).on_Board = false;
            } else if ((getNew_x(player_1.get(5)) == s.x) && !is_protected(player_1.get(5), 5)) {
                player_1.get(5).x = 1;
                player_1.get(5).on_Board = false;
            } else if ((getNew_x(player_1.get(6)) == s.x) && !is_protected(player_1.get(6), 6)) {
                player_1.get(6).x = 1;
                player_1.get(6).on_Board = false;
            } else if ((getNew_x(player_1.get(7)) == s.x) && !is_protected(player_1.get(7), 7)) {
                player_1.get(7).x = 1;
                player_1.get(7).on_Board = false;
            }
        }
        player_1.get(i).x = s.x;
        player_1.get(i).on_Board = s.on_Board;
    }

    State deepCopy() {
        State s = new State();
        for (int i = 0; i < player_1.size(); i++) {
            s.player_1.get(i).x = this.player_1.get(i).x;
            s.player_1.get(i).on_Board = this.player_1.get(i).on_Board;
        }
        s.n = this.n;
        return s;
    }

    List<State> getNextState(int num) {

        List<State> nextState = new LinkedList<>();
        List<State> onlyKhalNextState = new LinkedList<>();
        Map<Stone, Integer> moves = checkMove(this.n, num, this.n.khal);
        boolean is_possible = false;

        for (Map.Entry<Stone, Integer> entry : moves.entrySet()) {
            Stone key = entry.getKey();
            Integer value = entry.getValue();
            State s = deepCopy();
            s.move(key, value);
            if (this.n.khal) {
                onlyKhalNextState.add(s);
                Map<Stone, Integer> not_khal_moves = s.checkMove(this.n, num, false);
                for (Map.Entry<Stone, Integer> khalEntry : not_khal_moves.entrySet()) {
                    is_possible = true;
                    Stone khalKey = khalEntry.getKey();
                    Integer khalValue = khalEntry.getValue();
                    State khalS = s.deepCopy();
                    khalS.move(khalKey, khalValue);

                    nextState.add(khalS);
                }
            } else {
                nextState.add(s);
            }
        }
        if (this.n.khal && !is_possible) {
            return onlyKhalNextState;
        }
        return nextState;
    }

    public State solvebfs(State startState) {
        Queue<State> queue = new LinkedList<>();
        int num = 2;
        queue.add(startState);
        while (!queue.isEmpty()) {
            State current = queue.poll();
            if (current.how_Win()) {

                System.out.println("you win !");

                return current;
            }

            List<State> nextStates = current.getNextState(num);
            for (State nextState : nextStates) {
                nextState.print();
                queue.add(nextState);
            }
            num = num + 1;
        }
        System.out.println("you lose");
        return startState;
    }

    public double evaluate() {
        int x;
        double evaluation = 0.0;

        for (x = 0; x < 4; x++) {
            if (player_1.get(x + 4).on_Board) {
                evaluation += 9.0;
            }

            if (player_1.get(x).on_Board) {
                evaluation -= 10.0;
            }

            if (player_1.get(x + 4).x >= 76) {
                evaluation += 7.5;
            }

            if (is_protected(player_1.get(x + 4), x + 4)) {
                evaluation += 5.0;
            }
            for (int j = 0; j < 4; j++) {
                if (player_1.get(x + 4).x == player_1.get(j).x - 2 || player_1.get(x + 4).x == player_1.get(j).x - 4
                        || player_1.get(x + 4).x == player_1.get(j).x - 3) {
                    evaluation += (double) player_1.get(j).x / 4;

                }
                if (player_1.get(x + 4).x == player_1.get(j).x - 6 || player_1.get(x + 4).x == player_1.get(j).x - 12
                        || player_1.get(x + 4).x == player_1.get(j).x - 10
                        || player_1.get(x + 4).x == player_1.get(j).x - 11
                        || player_1.get(x + 4).x == player_1.get(j).x - 25
                        || player_1.get(x + 4).x == player_1.get(j).x - 26) {
                    evaluation += (double) player_1.get(j).x / 6;

                }
                if (player_1.get(x + 4).x == player_1.get(j).x + 2 || player_1.get(x + 4).x == player_1.get(j).x + 4
                        || player_1.get(x + 4).x == player_1.get(j).x + 3) {
                    evaluation -= (double) player_1.get(x + 4).x / 3;

                }
                if (player_1.get(x + 4).x == player_1.get(j).x + 6 || player_1.get(x + 4).x == player_1.get(j).x + 12
                        || player_1.get(x + 4).x == player_1.get(j).x + 10
                        || player_1.get(x + 4).x == player_1.get(j).x + 11
                        || player_1.get(x + 4).x == player_1.get(j).x + 25
                        || player_1.get(x + 4).x == player_1.get(j).x + 26) {
                    evaluation -= (double) player_1.get(x + 4).x / 5;

                }
            }

            evaluation -= (double) player_1.get(x).x;
            evaluation += (double) player_1.get(x + 4).x;
        }

        return evaluation;
    }

    public List<State> allNardOfState() {
        List<State> states = new LinkedList<>();
        nard banj = new nard(25, true, 0.09375);
        State s1 = deepCopy();
        s1.n = banj;

        nard dast = new nard(10, true, 0.09375);
        State s2 = deepCopy();
        s2.n = dast;

        nard doa = new nard(2, false, 0.234375);
        State s3 = deepCopy();
        s3.n = doa;

        nard shakeh = new nard(6, false, 0.015625);
        State s4 = deepCopy();
        s4.n = shakeh;

        nard bara = new nard(12, false, 0.015625);
        State s5 = deepCopy();
        s5.n = bara;

        nard three = new nard(3, false, 0.3125);
        State s6 = deepCopy();
        s6.n = three;

        nard four = new nard(4, false, 0.234375);
        State s7 = deepCopy();
        s7.n = four;

        states.add(s1);
        states.add(s2);
        states.add(s3);
        states.add(s4);
        states.add(s5);
        states.add(s6);
        states.add(s7);

        return states;
    }

  /*  public void printBoard() {
        System.out.println("\t\t\t\t________________");
        int c = 0;
        for (int i = 8; i > 0; i--) {
            System.out.print("\t\t\t\t| ");
            List<Boolean> stones = new LinkedList<>();

            for (int j = 0; j < 3; j++) {
                if (j == 0) {
                    stones = isStonesIndex(i + 60 + c);
                    int count = stonesInPosCount(i + 60 + c);
                    int spacesAroundeStone = (4 - count) / 2;

                    if (spacesAroundeStone % 2 != 0) {
                        spacesAroundeStone++;
                    }
                    for (int k = 0; k < spacesAroundeStone; k++) {
                        System.out.print(" ");
                    }
                    for (int k = 0; k < stones.size(); k++) {
                        if (stones.get(k)) {
                            if (k < 4) {
                                System.out.print("♟");
                            } else {
                                System.out.print("🐴");
                            }
                        }
                    }
                    for (int k = 0; k < spacesAroundeStone; k++) {
                        System.out.print(" ");
                    }
                    System.out.print(" | ");
                }
                if (j == 1) {
                    stones = isStonesIndex(i + 60 + c);
                    int count = stonesInPosCount(i + 60 + c);
                    int spacesAroundeStone = (4 - count) / 2;

                    if (spacesAroundeStone % 2 != 0) {
                        spacesAroundeStone++;
                    }
                    for (int k = 0; k < spacesAroundeStone; k++) {
                        System.out.print(" ");
                    }
                    for (int k = 0; k < stones.size(); k++) {
                        if (stones.get(k)) {
                            if (k < 4) {
                                System.out.print("♟");
                            } else {
                                System.out.print("🐴");
                            }
                        }
                    }
                    for (int k = 0; k < spacesAroundeStone; k++) {
                        System.out.print(" ");
                    }
                    System.out.print(" | ");

                } else {

                }
            }
            c++;
            System.out.println("\n\t\t\t\t________________");

        }
    }

    public List<Boolean> isStonesIndex(int index) {
        List<Boolean> stones = new LinkedList<>();
        for (int i = 0; i < 8; i++) {
            if (i < 4) {
                if (player_1.get(i).x == index
                        || (getNew_x(player_1.get(i)) > 76 && getNew_x(player_1.get(i)) + index == 84)) {
                    stones.add(true);
                } else {
                    stones.add(false);

                }
            } else {
                if (getNew_x(player_1.get(i)) == index
                        || (getNew_x(player_1.get(i)) < -76 && getNew_x(player_1.get(i)) + index == -84)) {
                    stones.add(true);
                } else {
                    stones.add(false);

                }
            }

        }
        return stones;
    }

    public List<Boolean> stonesInPosCount(int index) {
        count = 0;
        for (int i = 0; i < 8; i++) {
            if (i < 4) {
                if (player_1.get(i).x == index) {
                    count++;
                }
            } else {
                if (getNew_x(player_1.get(i)) == index) {
                    count++;
                }
            }

        }
        return count;
    }*/
}
