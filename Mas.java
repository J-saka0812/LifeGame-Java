import java.util.Random;

public class Mas {

	String masName;
	int masNum;
	int getMoney;
	int expenseMoney;
	Random rand = new Random();
	
	public Mas(int masNum,int getMoney,int expenseMoney) {
		this.masNum = setMasNum(masNum);
		this.getMoney = setGetMoney(getMoney);
		this.expenseMoney = setExpenseMoney(expenseMoney);
	}
	
	public Mas(int masNum) {this.masNum = setMasNum(masNum);}
	
	public Mas(Mas mas) {}
	
	public int setMasNum(int masNum) {
		return this.masNum = masNum;
	}
	
	public int setGetMoney(int getMoney) {
		return this.getMoney = getMoney;
	}
	
	public int setExpenseMoney(int expenseMoney) {
		return this.expenseMoney = expenseMoney;
	}
	
	public int getNum() {
		return this.masNum;
	}
	
	public int getGetMoney() {
		return this.getMoney;
	}
	
	public int getExpenseMoney() {
		return this.expenseMoney;
	}
	
	public String setMasName(String masName) {
		return this.masName = masName;
	}
	
	public String getMasName() {
		return this.masName;
	}
	
	

	public Player Loto(Player player) {return player;}
	public Player GoTrip(Player player) {return player;}
	public Player GoAbroadTrip(Player player) {return player;}
	public Player PayPattern(Player player) {return player;}
	public Player IncomePattern(Player player) {return player;}
}