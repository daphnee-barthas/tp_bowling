package bowling;

import java.util.ArrayList;
import java.util.List;

/**
 * Cette classe a pour but d'enregistrer le nombre de quilles abattues lors des
 * lancers successifs d'<b>un seul et même</b> joueur, et de calculer le score
 * final de ce joueur
 */
public class PartieMonoJoueur {

	private static final int NOMBRE_DE_TOURS = 10;

	private final List<Tour> tours = new ArrayList<>();
	/** Indice (à partir de 0) du tour courant dans la liste des tours */
	private int indiceTourCourant = 0;

	/**
	 * Constructeur
	 */
	public PartieMonoJoueur() {
		for (int i = 1; i < NOMBRE_DE_TOURS; i++) {
			tours.add(new TourOrdinaire());
		}
		tours.add(new DernierTour());
		for (int i = 0; i < NOMBRE_DE_TOURS - 1; i++) {
			tours.get(i).setSuivant(tours.get(i + 1));
		}
	}

	/**
	 * Cette méthode doit être appelée à chaque lancer de boule
	 *
	 * @param nombreDeQuillesAbattues le nombre de quilles abattues lors de ce lancer
	 * @throws IllegalStateException    si la partie est terminée
	 * @throws IllegalArgumentException si le nombre de quilles est impossible
	 *                                  (négatif ou supérieur au nombre de
	 *                                  quilles debout)
	 * @return vrai si le joueur doit lancer à nouveau pour continuer son tour, faux sinon
	 */
	public boolean enregistreLancer(int nombreDeQuillesAbattues) {
		if (estTerminee()) {
			throw new IllegalStateException("La partie est terminée");
		}
		Tour tourCourant = tours.get(indiceTourCourant);
		boolean leTourContinue = tourCourant.enregistreLancer(nombreDeQuillesAbattues);
		if (!leTourContinue) {
			indiceTourCourant++;
		}
		return leTourContinue;
	}

	/**
	 * Cette méthode donne le score du joueur.
	 * Si la partie n'est pas terminée, on considère que les lancers restants
	 * abattent 0 quille.
	 * @return Le score du joueur
	 */
	public int score() {
		return tours.stream().mapToInt(Tour::score).sum();
	}

	/**
	 * @return vrai si la partie est terminée pour ce joueur, faux sinon
	 */
	public boolean estTerminee() {
		return indiceTourCourant >= NOMBRE_DE_TOURS;
	}

	/**
	 * @return Le numéro du tour courant [1..10], ou 0 si le jeu est fini
	 */
	public int numeroTourCourant() {
		return estTerminee() ? 0 : indiceTourCourant + 1;
	}

	/**
	 * @return Le numéro du prochain lancer pour tour courant [1..3], ou 0 si le jeu
	 *         est fini
	 */
	public int numeroProchainLancer() {
		return estTerminee() ? 0 : tours.get(indiceTourCourant).nombreDeLancers() + 1;
	}

}
