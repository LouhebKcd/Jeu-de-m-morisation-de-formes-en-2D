package controleur;

public interface ModeleEcoutable {
	
    public void addEcouteur(ModeleEcoutable e);

	public void deleteEcouteur(ModeleEcoutable e);

	public void modeleMisAJour();
}
