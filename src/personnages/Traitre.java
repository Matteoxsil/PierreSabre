package personnages;
import java.util.Random;
public class Traitre extends Samourai{
	private int niveauTraitrise =0;

	public Traitre(String name, String seigneur, String favoriteDrink, int money) {
		super(name, seigneur, favoriteDrink, money);
		// TODO Auto-generated constructor stub
	}
	@Override
	public void direBonjour() {
		super.direBonjour();
		parler("Mais je suis un traitre de niveau "+ niveauTraitrise + " Chut !");
	}
	
	public void ranconner(Commercant commercant) {
		if(niveauTraitrise < 3) {
			int argentCommercant = commercant.getMoney();
			int argentRanconner = argentCommercant * 2/10;
			commercant.perdreArgent(argentRanconner);
			gagnerArgent(argentRanconner);
			niveauTraitrise++;
			parler("Si tu veux ma protetion contre les Yakuzas, il va falloir payer ! Donne-moi "+ argentRanconner + " sous ou gare à toi !");
			commercant.parler("Tout de suite grand "+ getName() + ".");
		}
		else {
			parler("Mince je ne peux plsu rançonner, personne sinon un samourai risque de me demasquer");
		}
		
	}
	
	public void faireLeGentil() {
		if(nombreConnaissance <1) {
			parler("snif je ne peux faire ami ami avec personne car je ne connais personne!");
			
		}
		else {
			Random random = new Random();
			Humain humain = memoire[random.nextInt(nombreConnaissance)];
			int don = getMoney() * 1/20;
			String nomAmi = humain.getName();
			parler("il faut absolument remontaer ma cote de confiance. Je vaus faire ami ami aavec "+ nomAmi);
			parler("Bonjour l'ami ! Je voudrai vous aider en vous donnant "+ don+ " sous.");
			humain.gagnerArgent(don);
			perdreArgent(don);
			humain.parler("Merci "+ getName() + " Vous êtes quelqu'un de bien");
			if(niveauTraitrise > 1) niveauTraitrise--;
		}
	}
}
