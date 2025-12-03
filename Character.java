import java.util.Random;
// DO NOT ADD ANY ADDITIONAL IMPORTS ------
// NOTE: NO USER INPUT LOGIC SHOULD BE HANDLED IN THIS CLASS AT ALL - DO NOT IMPORT SCANNER.

public class Character {
	// TODO: Attributes
	String name;
	int maxHP;
	int currHp;
	int attack;
	int defense;


	// Default Constructor - DO NOT MODIFY
	public Character() {};

	// Constructor that should take in name, maxHp, attack, and defense, and set all attribute value
	// DO NOT MODIFY PARAMETERS
	public Character(String name, int maxHP, int attack, int defense) {
		this.name = name;
		this.maxHP = maxHP;
		this.currHp = maxHP;
		this.attack = attack;
		this.defense = defense;
	}

	// Implement all of the following getters for all attributes
	// DO NOT DELETE ANY GETTER - MODIFY RETURN AS NEEDED
	public String getName() {
		return this.name;
	}

	public int getMaxHP() {
		return this.maxHP;
	}

	public int getCurrHp() {
		return this.currHp;
	}

	public int getAttack() {
		return this.attack;
	}

	public int getDefense() {
		return this.defense;
	}

	// Implement all of the following setters for all attributes
	// DO NOT DELETE ANY SETTER - MODIFY RETURN & PARAMETERS AS NEEDED
	public void  setName(String name) {
		this.name= name;
	}

	public void setMaxHP(int maxHP) {
		this.maxHP= maxHP;
	}

	public void setCurrHp(int currHp) {
		this.currHp= currHp;
	}

	public void setAttack(int attack) {
		this.attack= attack;
	}

	public void setDefense(int defense) {
		this.defense= defense;
	}

	// TODO: Implement heal() - DO NOT MODIFY METHOD HEADER.
	public void heal(int numCharacters) {
		Random randomNum = new Random();
		int healAmount = randomNum.nextInt(6) + 5;
		this.currHp += healAmount;
		if (this.currHp > this.maxHP) { //to avoid going over the maxHP
			this.currHp = this.maxHP;
		}
	}
		

	// TODO: Implement attack() - DO NOT MODIFY METHOD HEADER.
	public void attack(Character opponent) {
		Random randomNum = new Random();
		int damage = (this.attack - opponent.getDefense()) + randomNum.nextInt(6);
		if (damage < 0) {
			damage = 0;
		}
		opponent.setCurrHp(opponent.getCurrHp() - damage); //update HP with damage received
		if (opponent.getCurrHp() < 0) {
			opponent.setCurrHp(0);
		}
	}

	// TODO: Implement calculateBestMove() - DO NOT MODIFY METHOD NAME. YOU MAY MODIFY THE METHOD RETURN & PARAMETERS AS NEEDED
	public int calculateBestMove(Character opponent) {
		int attackCount = this.attack - opponent.getDefense();
		if (attackCount < 0) {
			attackCount = 0;
		}
		int healCount = this.maxHP - this.currHp;
		if (attackCount >= healCount) {			//used from cl2 smart and normal computer
			return 1;
		}
		return 2;
	}

	// Default toString() method already implemented. You may modify if you'd like, or leave it as is.
	// DO NOT DELETE
	@Override
    public String toString() {
        return this.name + ", HP=" + this.currHp + ", Attack=" + this.attack + ", Defense=" + this.defense;
    }

    // TODO: Implement any additional methods as needed for character logic.
}