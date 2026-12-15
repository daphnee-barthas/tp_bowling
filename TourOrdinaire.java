package bowling;

/**
 * Un tour ordinaire (tours 1 à 9) : 2 lancers au maximum, un seul en cas de
 * strike.
 */
class TourOrdinaire extends Tour {

	private static final int LANCERS_MAXIMUM = 2;

	@Override
	boolean estTermine() {
		return estStrike() || nombreDeLancers() == LANCERS_MAXIMUM;
	}

	@Override
	int quillesDebout() {
		return NOMBRE_DE_QUILLES - sommeDesLancers();
	}
}
