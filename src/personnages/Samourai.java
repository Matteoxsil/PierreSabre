package personnages;

public class Samourai extends Ronin {
	String seigneur;

	public Samourai(String name, String seigneur, String favoriteDrink, int money) {
		super(name, favoriteDrink, money);
		this.seigneur = seigneur;
		}
	@Override
	public void direBonjour() {
		super.direBonjour();
		parler("je suis fier de servir le seigneur "+seigneur+".");
	}
	@Override
	public void boire() {
		String boisson = "thé";
		parler("tiens qu'est ce que je vais prendre aujourd'hui ? Tiens je vais prendre du "+boisson);
	}
	
}
