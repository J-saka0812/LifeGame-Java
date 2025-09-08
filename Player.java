
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Player {

    String name;
    int num;
    int money;
    boolean goal;
    int nowMas;
    Scanner sc = new Scanner(System.in);
    Random rand = new Random();

    public Player(String name, int num, int money, boolean goal, int nowMas) {
        this.name = setName(name);
        this.num = setNum(num);
        this.money = setMoney(money);
        this.goal = setGoal(goal);
        this.nowMas = setNowMas(nowMas);
    }

    public Player Step(Player player, ArrayList<Mas> masList) {
        int stepNum;
        System.out.print(player.name + player.num + "のターンなのだ！");
        System.out.print("サイコロを振るのだ！");
        sc.nextLine();
        stepNum = rand.nextInt(6) + 1;
        System.out.println(stepNum);
        System.out.println("");
        System.out.println("-----------------------");
        System.out.println("");
        System.out.println(stepNum + "マス進むのだ！");
        
        player.nowMas += stepNum;

        if (player.nowMas > masList.size()) {
            player.nowMas = masList.size();
        }
        Mas stepMas = masList.get(player.nowMas -1);
        if (stepMas instanceof IncomeMas incM) {
            System.out.println("");
            System.out.println("やった" + incM.masName + "なのだ！");
            incM.IncomePattern(player,incM);
        } else if (stepMas instanceof PayMas payM) {
            System.out.println("ぐすん‥" + payM.masName + "で出費なのだ。。");
            payM.PayPattern(player,payM);
        } else if (stepMas instanceof EventMas eveM) {
            if (stepMas.getMasName().equals("宝くじ")) {
                System.out.println("やった" + eveM.masName + "当たったのだ！");
                player = eveM.Loto(player);
            } else if (eveM.getMasName().equals("別府旅行")) {
                System.out.println(eveM.masName + "に行くのだ！");
                player = eveM.GoTrip(player);
            } else if (eveM.getMasName().equals("韓国旅行")) {
                System.out.println("思い切って" + eveM.masName + "なのだ！");
                player = eveM.GoAbroadTrip(player);
            }
        } else if (player.nowMas == masList.size()) {
            player.goal = true;
            System.out.println("-----------------------");
            System.out.println("");
            System.out.println("やった、ゴールなのだ！");
            System.out.println(player.name + player.num + "の所持金: " + player.money + "円なのだ");
            System.out.println("-----------------------");
            System.out.println("");
        }
        return player;
    }

    public String setName(String name) {
        return this.name = name;
    }

    public int setNum(int num) {
        return this.num = num;
    }

    public int setMoney(int money) {
        return this.money = money;
    }

    public boolean setGoal(boolean goal) {
        return this.goal = goal;
    }

    public int setNowMas(int nowMas) {
        return this.nowMas = nowMas;
    }

    public String getName() {
        return this.name;
    }

    public int getNum() {
        return this.num;
    }

    public int getMoney() {
        return this.money;
    }

    public boolean getGoal() {
        return this.goal;
    }

    public int getNowMas() {
        return this.nowMas;
    }
}
