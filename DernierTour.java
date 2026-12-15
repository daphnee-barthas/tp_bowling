package bowling;

/**
 * Le dernier tour (tour 10) : 2 lancers, plus un lancer supplémentaire en cas
 * de spare, ou deux lancers supplémentaires en cas de strike. Après un strike
 * ou un spare, les quilles sont remises en place.
 */
class DernierTour extends Tour {

	private static final int LANCERS_SANS_BONUS = 2;
	private static final int LANCERS_AVEC_BONUS = 3;

	@Override
	boolean estTermine() {
		if (nombreDeLancers() < LANCERS_SANS_BONUS) {
			return false;
		}
		if (nombreDeLancers() == LANCERS_AVEC_BONUS) {
			return true;
		}
		// Après 2 lancers : on continue seulement si on a fait un strike ou un spare
		return !(estStrike() || estSpare());
	}

	@Override
	int quillesDebout() {
		int debout = NOMBRE_DE_QUILLES;
		for (int quilles : lancers()) {
			debout -= quilles;
			if (debout == 0) {
				debout = NOMBRE_DE_QUILLES; // les quilles sont remises en place
			}
		}
		return debout;
	}
}
