package bowling;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Un tour (frame) d'une partie de bowling.
 * <p>
 * Un tour mémorise les lancers qui y ont été effectués et connaît le tour qui
 * le suit, ce qui lui permet de calculer ses propres points bonus (spare ou
 * strike) sans que la partie ait à connaître les règles de calcul.
 * <p>
 * Les règles propres au dernier tour sont portées par {@link DernierTour}.
 */
abstract class Tour {

	/** Nombre de quilles à abattre pour réussir un spare ou un strike */
	static final int NOMBRE_DE_QUILLES = 10;

	private final List<Integer> lancers = new ArrayList<>();
	private Tour suivant;

	/**
	 * Indique quel est le tour qui suit celui-ci.
	 *
	 * @param suivant le tour suivant (null s'il s'agit du dernier tour)
	 */
	void setSuivant(Tour suivant) {
		this.suivant = suivant;
	}

	/**
	 * Enregistre un lancer dans ce tour.
	 *
	 * @param nombreDeQuillesAbattues le nombre de quilles abattues par ce lancer
	 * @return vrai si le joueur doit lancer à nouveau pour continuer ce tour
	 * @throws IllegalStateException    si le tour est déjà terminé
	 * @throws IllegalArgumentException si le nombre de quilles est impossible
	 */
	boolean enregistreLancer(int nombreDeQuillesAbattues) {
		if (estTermine()) {
			throw new IllegalStateException("Ce tour est déjà terminé");
		}
		if (nombreDeQuillesAbattues < 0 || nombreDeQuillesAbattues > quillesDebout()) {
			throw new IllegalArgumentException("Nombre de quilles impossible : "
					+ nombreDeQuillesAbattues + " (quilles debout : " + quillesDebout() + ")");
		}
		lancers.add(nombreDeQuillesAbattues);
		return !estTermine();
	}

	/**
	 * @return vrai si le joueur n'a plus de lancer à faire dans ce tour
	 */
	abstract boolean estTermine();

	/**
	 * @return le nombre de quilles encore debout avant le prochain lancer
	 */
	abstract int quillesDebout();

	/**
	 * @return vrai si le premier lancer a abattu les 10 quilles
	 */
	boolean estStrike() {
		return !lancers.isEmpty() && lancers.get(0) == NOMBRE_DE_QUILLES;
	}

	/**
	 * @return vrai si les 10 quilles ont été abattues en 2 lancers exactement
	 */
	boolean estSpare() {
		return !estStrike() && lancers.size() >= 2
				&& lancers.get(0) + lancers.get(1) == NOMBRE_DE_QUILLES;
	}

	/**
	 * @return le nombre de lancers déjà effectués dans ce tour
	 */
	int nombreDeLancers() {
		return lancers.size();
	}

	/**
	 * @return les lancers de ce tour (lecture seule)
	 */
	List<Integer> lancers() {
		return Collections.unmodifiableList(lancers);
	}

	/**
	 * @return les points de ce tour, bonus compris. Les lancers qui n'ont pas
	 *         encore eu lieu comptent pour 0 quille.
	 */
	int score() {
		return sommeDesLancers() + bonus();
	}

	/**
	 * @return la somme des quilles abattues par les lancers de ce tour
	 */
	int sommeDesLancers() {
		return lancers.stream().mapToInt(Integer::intValue).sum();
	}

	/**
	 * @return le bonus de ce tour : les 2 lancers suivants pour un strike, le
	 *         lancer suivant pour un spare, 0 sinon
	 */
	int bonus() {
		if (estStrike()) {
			return sommeDesProchainsLancers(2);
		}
		if (estSpare()) {
			return sommeDesProchainsLancers(1);
		}
		return 0;
	}

	/**
	 * Additionne les n premiers lancers qui suivent ce tour, en parcourant si
	 * besoin plusieurs tours successifs.
	 */
	private int sommeDesProchainsLancers(int n) {
		int somme = 0;
		int restants = n;
		Tour tour = suivant;
		while (tour != null && restants > 0) {
			List<Integer> lancersDuTour = tour.lancers();
			int pris = Math.min(restants, lancersDuTour.size());
			for (int i = 0; i < pris; i++) {
				somme += lancersDuTour.get(i);
			}
			restants -= pris;
			tour = tour.suivant;
		}
		return somme;
	}
}
