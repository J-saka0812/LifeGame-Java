
public class EventMas extends Mas implements Actionable {

    //	Random rand = new Random();
    public EventMas(int masNum) {
        super(masNum);
        int eveNum = rand.nextInt(3) + 1;
        switch (eveNum) {
            case 1:
                this.masName = setMasName("宝くじ");
                break;
            case 2:
                this.masName = setMasName("別府旅行");
                break;
            case 3:
                this.masName = setMasName("韓国旅行");
        }
    }

    public Player Loto(Player player) {
        int lotoNum = rand.nextInt((10) + 1);
        if (lotoNum >= 0 && lotoNum <= 5) {
            this.getMoney = setGetMoney(1000);
            player.money += player.setMoney(this.getMoney);
            System.out.println("宝くじで5等があたって" + getGetMoney() + "円手に入れたのだ！");
            System.out.println("ちょっとラッキーなのだ！");
        } else if (lotoNum >= 6 && lotoNum <= 7) {
            this.getMoney = setGetMoney(2000);
            player.money += player.setMoney(this.getMoney);
            System.out.println("宝くじで4等があたって" + getGetMoney() + "円手に入れたのだ！");
            System.out.println("ラッキーなのだ！");
        } else if (lotoNum == 8) {
            this.getMoney = setGetMoney(3000);
            player.money += player.setMoney(this.getMoney);
            System.out.println("宝くじで3等があたって" + getGetMoney() + "円手に入れたのだ！");
            System.out.println("まずまずラッキーなのだ！");
        } else if (lotoNum == 9) {
            this.getMoney = setGetMoney(5000);
            player.money += player.setMoney(this.getMoney);
            System.out.println("宝くじで2等があたって" + getGetMoney() + "円手に入れたのだ！");
            System.out.println("うれしすぎて鼻血がでそうなのだ！");
        } else {
            this.getMoney = setGetMoney(10000);
            player.money += player.setMoney(this.getMoney);
            System.out.println("宝くじで1等があたって" + getGetMoney() + "円手に入れたのだ！");
            System.out.println("僕は明日死んでしまうのだ‥");
        }
        System.out.println("-----------------------");
        System.out.println("");
        System.out.println(player.name + player.num + "の所持金: " + player.money + "円なのだ");
        System.out.println("-----------------------");
        System.out.println("");
        return player;
    }

    public Player GoTrip(Player player) {
        int tripPlace = rand.nextInt((3) + 1);
        switch (tripPlace) {
            case 1:
                this.expenseMoney = setExpenseMoney(2000);
                player.money -= player.setMoney(this.expenseMoney);
                break;
            case 2:
                this.expenseMoney = setExpenseMoney(3000);
                player.money -= player.setMoney(this.expenseMoney);
                break;
            case 3:
                this.expenseMoney = setExpenseMoney(5000);
                player.money -= player.setMoney(this.expenseMoney);
                break;
            default:
        }
        System.out.println("奮発して別府旅行で" + getExpenseMoney() + "円出費してしまったのだ‥");
        System.out.println("-----------------------");
        System.out.println("");
        System.out.println(player.name + player.num + "の所持金: " + player.money + "円なのだ");
        System.out.println("-----------------------");
        System.out.println("");
        return player;
    }

    public Player GoAbroadTrip(Player player) {
        int tripPlace = rand.nextInt((3) + 1);
        switch (tripPlace) {
            case 1:
                this.expenseMoney = setExpenseMoney(5000);
                player.money -= player.setMoney(this.expenseMoney);
                break;
            case 2:
                this.expenseMoney = setExpenseMoney(7000);
                player.money -= player.setMoney(this.expenseMoney);
                break;
            case 3:
                this.expenseMoney = setExpenseMoney(10000);
                player.money -= player.setMoney(this.expenseMoney);
                break;
            default:
        }

        System.out.println("大奮発して韓国旅行で" + getExpenseMoney() + "円出費してしまったのだ‥");
        System.out.println("-----------------------");
        System.out.println("");
        System.out.println(player.name + player.num + "の所持金: " + player.money + "円なのだ");
        System.out.println("-----------------------");
        System.out.println("");
        return player;
    }

}
