package ma.fsr.jakartaee.models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class Sport implements Serializable {

	private static final long serialVersionUID = 1L;
	//VARIABLES MEMBRES
	private int identifiant;
	
        //@NotNull(message = "Le nom du sport est obligatoire")
	//Validation pas la validateur ObligatoireValidator
	private String nom;
	//@NotNull(message = "Le nombre de joueurs du sport est obligatoire")
	//@Min(value = 1, message="Le nombre de joueurs doit être compris entre 1 et 10")
	//@Max(value = 10, message="Le nombre de joueurs doit être compris entre 1 et 10")
        @NotNull(message="{sport.erreur.nombreJoueurs}")
	@Min(value = 1, message="{sport.erreur.nombreJoueurs}")
	@Max(value = 10, message="{sport.erreur.nombreJoueurs}")
	private int nombreJoueurs;
        //@NotNull
	//@Size(min = 1, message = "Au moins un terrain doit être sélectionné")
	private List<Terrain> terrainsCompatibles;

	//ACCESSEURS/MUTATEURS
	public int getIdentifiant() {
		return identifiant;
	}
	public void setIdentifiant(int identifiant) {
		this.identifiant = identifiant;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public int getNombreJoueurs() {
		return nombreJoueurs;
	}
	public void setNombreJoueurs(int nombreJoueurs) {
		this.nombreJoueurs = nombreJoueurs;
	}
	public List<Terrain> getTerrainsCompatibles() {
		return terrainsCompatibles;
	}
	public void setTerrainsCompatibles(List<Terrain> terrainsCompatibles) {
		this.terrainsCompatibles = terrainsCompatibles;
	}
	
	//CONSTRUCTEURS
	public Sport() {
		//this.terrainsCompatibles=new ArrayList<Terrain>();
	}
	public Sport(String nom) {
		this();
		this.setNom(nom);
	}
	public Sport(String nom, int nombreJoueurs) {
		this(nom);
		this.setNombreJoueurs(nombreJoueurs);
	}	
}
