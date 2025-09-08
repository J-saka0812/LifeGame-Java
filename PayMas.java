
public class PayMas extends Mas {

    public PayMas(int masNum) {
        super(masNum);
        int payNum = rand.nextInt(3) + 1;
        switch (payNum) {
            case 1:
                this.masName = setMasName("買い物");
                break;
            case 2:
                this.masName = setMasName("飲み会");
                break;
            case 3:
                this.masName = setMasName("結婚式");
            default:
        }
    }

    public Player PayPattern(Player player, PayMas payM) {
        switch (payM.getMasName()) {
            case "買い物":
                this.expenseMoney = setExpenseMoney(1000);
                System.out.println("食品を買って" + getExpenseMoney() + "円消費したのだ");
                break;
            case "飲み会":
                this.expenseMoney = setExpenseMoney(3000);
                System.out.println("飲みすぎて" + getExpenseMoney() + "円消費したのだ");
                break;
            case "結婚式":
                this.expenseMoney = setExpenseMoney(5000);
                System.out.println("ご祝儀で" + getExpenseMoney() + "円消費したのだ");
                break;
            default:
        }
        System.out.println("-----------------------");
        System.out.println("");
        player.money -= this.expenseMoney;
        System.out.println(player.name + player.num + "の所持金: " + player.money + "円なのだ");
        System.out.println("-----------------------");
        System.out.println("");
        return player;
    }
}
