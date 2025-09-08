
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        System.out.println("");
        System.out.println("---人生ゲームスタートなのだ！---");
        System.out.println("司会もプレイヤーもズンダもんがお送りするのだ");
        System.out.println("");

        boolean allGoal = false;

        GamaMaster gm = new GamaMaster();
        ArrayList<Player> playerList = gm.getPlayerList();
        // Player p1 = playerList.get(1);
        // Player p2 = playerList.get(2);
        int playerLen = playerList.size();

        while (!allGoal) {
            allGoal = true; // 毎ターン開始時にリセット

            for (int i = 0; i < playerLen; i++) {
                Player p = playerList.get(i);

                if (!p.goal) {
                    p.Step(p, gm.getMasList());

                    if (p.money < 0) {
                        System.out.println(p.getName() + p.getNum() + "は借金生活なのだ‥");
                        System.out.println("-----------------------");
                        System.out.println("");
                    }
                }

                if (!p.goal) {
                    allGoal = false; // 1人でもゴールしていなければ false
                }
            }

            if (allGoal) {
                System.out.println("みんなゴールしたのだ！！");
                System.out.println("-----------------------");
                System.out.println("");
                break;
            }

            System.out.println("-----------------------");
            System.out.println("");
            for (Mas m : gm.getMasList()) {
                System.out.println(m.masNum + ": " + m.masName);
            }
            System.out.println("-----------------------");
            System.out.println("");
            for (int i = 0; i < playerLen; i++) {
                Player p = playerList.get(i);
                if (!p.goal) {
                    System.out.println("現在の" + p.getName() + p.getNum() + ": " + p.getNowMas());
                    System.out.println("-----------------------");
                    System.out.println("");
                }else{
                    System.out.println(p.getName() + p.getNum() + ": ゴールで待機中なのだ");
                    System.out.println("暇そうなのだ‥");
                    System.out.println("-----------------------");
                    System.out.println("");
                }
                }
            }

            gm.Result(playerList);
        }

    }

// }
//   if (!p1.getGoal()) {
//       p1.Step(p1, gm.getMasList());
//   }
//   if (!p2.getGoal()) {
//       p2.Step(p2, gm.getMasList());
