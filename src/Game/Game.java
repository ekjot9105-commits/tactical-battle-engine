package Game;
import java.util.Scanner;
class Character{
    String name;
    int health;
    int attack;
    int defence;
    Character(String name, int health, int attack, int defence){
        this.name= name;
        this.attack = attack;
        this.health = health;
        this.defence = defence;
    }

    public boolean isAlive() {
        return health >0;
    }

    public void showStates() {
        System.out.println("name " +
                name  + "| attack " +attack+ "|HP "+health + "| defence "+ defence);
    }

    public void attack(Character hero) {
        int damage = Math.max(1, attack - hero.defence);
        hero.health -=damage;
        System.out.println( name + " attacks "+ hero.name +" "+ damage +"damge");
    }
}

public class Game {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Character hero = new Character("ekjot", 100, 40, 15);
        Character enemy = new Character("enemy", 120, 30, 10);
        System.out.println("======Battle Game======");
        while(hero.isAlive() && enemy.isAlive()){
            System.out.println("-------------------");
            hero.showStates();
            enemy.showStates();
            System.out.println("1.Attack");
            System.out.println("2.Defence");
            System.out.println("Choose action!");
            int choice = sc.nextInt();
            if(choice == 1){
                hero.attack(enemy);
            }else {
                System.out.println("you defence!");
                hero.defence +=5;
            }
            if(enemy.isAlive()){
                enemy.attack(hero);
            }
            }
        if(hero.isAlive()){
            System.out.println("you won");
        }else System.out.println("you loss");

        }
    }


