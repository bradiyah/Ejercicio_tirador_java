import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class Main {
    public static void main(String[] args) {

    }

    public static int getDamage (int speed, int armor, int distance) {
      int damage;
      if (distance <= 3) {
        return damage = (speed / 10);
      } else if (speed > 500 && distance < 20) {
        return damage = (speed / 10);
      } else if (speed > 500 && distance > 20) {
        return ((speed / 10) - armor);
      } else {
        return damage = (speed / 10) - armor - (distance / 10);
      }


      if (damage < 0) {
        return damage = 0;
        };

      return damage;
    };


    public static boolean isDeadByBodyShot (int life, int damage) {

      int restaVida = life - damage;

      if (restaVida <= 0) {
        return true;
      } else {
        return false;
      }

    };





    public static int getNumObjects (boolean[][] map){










      return 0;
    }

    public static boolean isHit (boolean [][] screen, int y, int x){
        return false;
    }

    public static boolean isHeadShot (boolean [][] screen, int y, int x){
        return false;
    }

    public static int[] getEnemyPosition (boolean[][] screen){
        return new int[]{0, 0};
    }

};
