
public class IncomeMas extends Mas {

    public IncomeMas(int masNum) {
        super(masNum);
        int incNum = rand.nextInt(3) + 1;
        switch (incNum) {
            case 1:
                this.masName = setMasName("給料日");
                break;
            case 2:
                this.masName = setMasName("臨時収入");
                break;
            case 3:
                this.masName = setMasName("ボーナス日");
        }
    }

    public Player IncomePattern(Player player, IncomeMas incM) {
        switch (incM.getMasName()) {
            case "給料日":
                this.getMoney = setGetMoney(5000);
                System.out.println(player.name + player.num + "は給料日で" + getGetMoney() + "円手に入れたのだ");
                break;
            case "臨時収入":
                this.getMoney = setGetMoney(7000);
                System.out.println(player.name + player.num + "は臨時ボーナスで" + getGetMoney() + "円手に入れたのだ");
                break;
            case "ボーナス日":
                this.getMoney = setGetMoney(10000);
                System.out.println(player.name + player.num + "はボーナスで" + getGetMoney() + "円手に入れたのだ");
                break;
            default:
        }
        player.money += this.getMoney;
        System.out.println("-----------------------");
        System.out.println("");
        System.out.println(player.name + player.num + "の所持金: " + player.money + "円なのだ");
        System.out.println("-----------------------");
        System.out.println("");
        return player;
    }

}
