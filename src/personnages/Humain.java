package personnages;
 
public class Humain {
	private String name;
	private String favoriteDrink;
	private int money;
	private int tailleMemoire = 30;

	protected Humain[] memoire = new Humain[30];
	protected int nombreConnaissance = 0;
	
	public Humain(String name, String favoriteDrink, int money) {
		super();
		this.name = name;
		this.favoriteDrink = favoriteDrink;
		this.money = money;
	}
	private void memoriser(Humain autreHumain) {
		if(nombreConnaissance <tailleMemoire) {
			memoire[nombreConnaissance] = autreHumain;
			nombreConnaissance++;
		}
		else {
			for(int i = 1; i< tailleMemoire; i++) {
				memoire[i-1] = memoire[i];
			}
			memoire[nombreConnaissance-1] = autreHumain;
		}
	}
	
	public void repondre(Humain autreHumain) {
		direBonjour();
		memoriser(autreHumain);
		
	}
	public void faireConnaissanceAvec(Humain autreHumain) {
		this.direBonjour();

		autreHumain.repondre(this);
		this.memoriser(autreHumain);
		
	}
	public void listerConnaissance() {
		StringBuilder listeConnaissance = new StringBuilder();
		listeConnaissance.append("je connais beaucoup de monde dont : ");

		for(int i = 0; i< nombreConnaissance; i++) {
			listeConnaissance.append(memoire[i].getName());
			if(i < nombreConnaissance-1)
				listeConnaissance.append(", ");

		}
		parler(listeConnaissance.toString());
	}
	protected void parler(String texte) {
		System.out.println("(" + name + ") - " + texte);
	}
	public void direBonjour() {
		parler("Bonjour ! Je m'appelle " + name + " et j'aime boire du " + favoriteDrink);
	}
	public void boire() {
		parler("MMMM, un bon verre de " + favoriteDrink + " ! GLOUPS !");
	}
	protected void gagnerArgent(int gain) {
		money += gain;
	}
	protected void perdreArgent(int perte) {
		money -= perte;
	}
	public void acheter(String bien, int prix) {
		if(prix <= money) {
			parler("J'ai " + money + " sous en poche. Je vais pouvoir m'acheter " + bien +" à " + prix +" sous.");
			perdreArgent(prix);
		}
		else {
			parler("Je n'ai que " + money + " sous en poche. Je ne peux pas m'offrir " + bien+ " à " + prix +" sous.");
		}
		
	}
	public String getName() {
		return name;
	}
	public int getMoney() {
		return money;
	}

	
	
}
