import java.nio.file.*;
import java.io.IOException;
import java.util.*;

public class LivreRepositoryFichier {
    private final Path chemin;
    private int nextId = 1;
    private final List<Livre> livres = new ArrayList<>();

    // TODO 1 : Constructeur prenant le nom du fichier, appelant chargerDepuisFichier()

    // TODO 2 : Méthode privée chargerDepuisFichier() lisant le fichier ligne par ligne

    // TODO 3 : Méthode privée sauvegarderDansFichier() écrivant tous les livres dans le fichier

    // TODO 4 : Méthode ajouter(Livre livre)

    // TODO 5 : Méthode listerTous() retournant une copie de la liste

    // TODO 6 : Méthode trouverParId(int id) retournant Optional<Livre>

    // TODO 7 : Méthode supprimer(int id) retournant boolean

    // TODO 8 : Getter getNextId()
}
