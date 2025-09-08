
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Random;

public class GamaMaster {

    ArrayList<Mas> masList;
    ArrayList<Player> playerList;
    Mas mas;
    Random rand = new Random();

    Player player;

    public GamaMaster() {

        this.masList = setMasList();
        this.playerList = setPlayerList();
    }

    public ArrayList<Mas> setMasList() {
        ArrayList<Mas> mList = new ArrayList<>();
        int masLen = rand.nextInt(10) + 10;
        StartMas start = new StartMas(1);
        this.mas = setStartMas(start);
        mList.add(this.mas);
        int decisionMas;

        for (int i = 2; i < masLen + 2; i++) {

            decisionMas = rand.nextInt(3) + 1;
            switch (decisionMas) {
                case 1:
                    IncomeMas incM = new IncomeMas(i);
                    this.mas = setIncomeMas(incM);
                    mList.add(this.mas);
                    break;
                case 2:
                    EventMas eveM = new EventMas(i);
                    this.mas = setEventMas(eveM);
                    mList.add(this.mas);
                    break;
                case 3:
                    PayMas payM = new PayMas(i);
                    this.mas = setPayMas(payM);
                    mList.add(this.mas);
                    break;
                default:
            }
        }

        GoalMas goal = new GoalMas(masLen + 2);
        this.mas = setGoalMas(goal);
        mList.add(this.mas);

        System.out.println("今回のステージはこれなのだー！");
        System.out.println("-----------------------");
        System.out.println("");
        for (Mas m : mList) {
            System.out.println(m.masNum + ": " + m.masName);
        }
        System.out.println("-----------------------");
        System.out.println("");
        System.out.println("");

        return this.masList = mList;
    }

    public ArrayList<Mas> getMasList() {
        return this.masList;
    }

    public ArrayList<Player> setPlayerList() {
        ArrayList<Player> pList = new ArrayList<>();
        int playerLen = rand.nextInt(3) + 2;
        for (int i = 0; i < playerLen; i++) {
            this.player = setPlayer("ズンダもん", i + 1, 5000, false, 1);
            pList.add(this.player);
        }
        System.out.println("続いてプレイヤーはこの人たちなのだ！");
        System.out.println("-----------------------");
        System.out.println("");
        for (Player p : pList) {
            System.out.println(p.name + p.num + ": " + "所持金: " + p.money + "円なのだ");
        }

        System.out.println("");
        System.out.println("-----------------------");
        System.out.println("");
        return this.playerList = pList;
    }

    // public Player Step(Player player) {
    //     int stepNum;
    //     System.out.print(player.name + player.num + "のターンなのだ！");
    //     System.out.print("サイコロを振るのだ！");
    //     sc.nextLine();
    //     stepNum = rand.nextInt(6) + 1;
    //     System.out.println(stepNum);
    //     System.out.println("");
    //     System.out.println("-----------------------");
    //     System.out.println("");
    //     System.out.println(stepNum + "マス進むのだ！");
    //     player.nowMas += stepNum;
    //     Mas stepMas = masList.get(player.nowMas);
    //     if (stepMas instanceof IncomeMas) {
    //         System.out.println("");
    //         System.out.println("やった" + ((IncomeMas) stepMas).masName + "なのだ！");
    //         stepMas.IncomePattern(player);
    //     } else if (stepMas instanceof PayMas) {
    //         stepMas.PayPattern(player);
    //     } else if (stepMas instanceof EventMas) {
    //         int eventPattern = rand.nextInt((3) + 1);
    //         switch (eventPattern) {
    //             case 1:
    //                 stepMas.Loto(player);
    //                 break;
    //             case 2:
    //                 stepMas.GoTrip(player);
    //                 break;
    //             case 3:
    //                 stepMas.GoAbroadTrip(player);
    //         }
    //     }
    //     return player;
    // }

    public void Result(ArrayList<Player> playerList) {
        System.out.println("---結果発表なのだー！！---");
        System.out.println("-----------------------");
        System.out.println("");

        playerList.sort(Comparator.comparingInt((Player p) -> p.money).reversed());
        for (int i = 0; i < playerList.size(); i++) {
            System.out.println(i + 1 + "位: " + playerList.get(i).getName() + playerList.get(i).getNum() + "    所持金: " + playerList.get(i).getMoney() + "円なのだ");
        }
        for (int i = 0; i < playerList.size(); i++) {
            if (playerList.get(i).money < 0) {
                System.out.println(playerList.get(i).name + playerList.get(i).num + "は借金返済できずに地下労働に強制送還されたのだ‥");
            }
        }
        System.out.println("-----------------------");
        System.out.println("");
        System.out.println("また遊んでくれなのだ！");
        System.out.println("-------GAME SET-------");
    }

    public ArrayList<Player> getPlayerList() {
        return this.playerList;
    }

    public Mas setMas(Mas mas) {
        return this.mas = mas;
    }

    public Mas setIncomeMas(IncomeMas mas) {
        return this.mas = mas;
    }

    public Mas setPayMas(PayMas mas) {
        return this.mas = mas;
    }

    public Mas setEventMas(EventMas mas) {
        return this.mas = mas;
    }

    public Mas getMas() {
        return this.mas;
    }

    public Mas getIncomeMas() {
        return this.mas;
    }

    public Mas getPayMas() {
        return this.mas;
    }

    public Mas getEventMas() {
        return this.mas;
    }

    public Mas setGoalMas(Mas mas) {
        return this.mas = mas;
    }

    public Mas getGoalMas() {
        return this.mas;
    }

    public Mas setStartMas(Mas mas) {
        return this.mas = mas;
    }

    public Mas getStartMas() {
        return this.mas;
    }

    public Player getPlayer() {
        return this.player;
    }

    public Player setPlayer(String name, int num, int money, boolean goal, int nowMas) {
        Player p = new Player(name, num, money, goal, nowMas);
        return this.player = p;
    }
}
