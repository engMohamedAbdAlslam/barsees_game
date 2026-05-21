package barsees;

import java.util.Random;

public class nard {
    boolean khal;
    int moving;
    double chance;

    public int generateRandomNumber() {
        Random random = new Random();
        int randomNumber = random.nextInt(100);
        if (randomNumber < 60) {
            return 1;
        } else {
            return 0;
        }
    }

    public nard() {

    }

    public nard(int moving, boolean khal, double chance) {
        this.khal = khal;
        this.moving = moving;
        this.chance = chance;
    }

    public nard s(boolean is_print) {
        nard n = new nard();
        for (int i = 0; i < 6; i++) {
            if (generateRandomNumber() == 1)
                n.moving = n.moving + 1;
        }
        if (n.moving == 1 || n.moving == 5) {
            n.khal = true;
        }
        switch (n.moving) {
            case 1:
                if (is_print)
                    System.out.println(" good luck you have khal + bang =25 ");
                n.moving = 25;
                n.chance = 0.09375;
                break;
            case 2:
                if (is_print)
                    System.out.println("you have foure = 4 ");
                n.moving = 4;
                n.chance = 0.234375;
                break;
            case 3:
                if (is_print)
                    System.out.println("you have three = 3 ");
                n.moving = 3;
                n.chance = 0.3125;
                break;
            case 4:
                if (is_print)
                    System.out.println("you have doaq = 2 ");
                n.moving = 2;
                n.chance = 0.234375;
                break;
            case 5:
                if (is_print)
                    System.out.println(" good luck you have khal + dest =10 ");
                n.moving = 10;
                n.chance = 0.09375;
                break;
            case 6:
                if (is_print)
                    System.out.println("you have shaka = 6 ");
                n.moving = 6;
                n.chance = 0.015625;
                break;
            case 0:
                if (is_print)
                    System.out.println("you have bara = 12 ");
                n.moving = 12;
                n.chance = 0.015625;
                break;

        }

        return n;
    }

}
