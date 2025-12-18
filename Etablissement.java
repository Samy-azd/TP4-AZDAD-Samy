package tp3;

public class Etablissement {
    private String nomBoutique;
    private Article[] articles;
    private int nbArticles;

    private BonDepot[] bonDepots;
    private int nbBonDepots;

    public Etablissement(String nomBoutique, int maxArticles, int  maxBonDepots) {
        this.nomBoutique = nomBoutique;
        this.articles = new Article[maxArticles];
        this.nbArticles = 0;

        this.bonDepots = new BonDepot[maxBonDepots];
        this.nbBonDepots = 0;
    }

    @Override
    public String toString(){
        String s = "Etablissement : " + nomBoutique + "\n\nArticles :\n";
        for (int i = 0 ; i < nbArticles; i++){
            s += articles[i].toString() + "\n";
        }
        s += "\nBon de dépot :\n";
        for (int i = 0 ; i < nbBonDepots; i++){
            s += bonDepots[i].toString() + "\n";
        }
        return s;
    }
    private void insererTrie(Article a){
        int i = nbArticles-1;
        while (i >= 0 && a.placerApres(articles[i])){
            articles[i+1] = articles[i];
            i--;
        }
        articles[i+1] = a;
        nbArticles++;
    }

    public void ajouterLivre(String description, double prix, int stock, String isbn,int pages ){
        insererTrie(new Livre(description,prix,stock,isbn,pages));
    }

    public void ajouterManuel(String description, double prix, int stock, String isbn,int pages, String matiere, String niveau){
        insererTrie(new Manuel(description,prix,stock,isbn,pages,matiere,niveau));
    }

    public void ajouterMagazine(String description, double prix, int stock, String issn,String periodicite, String date){
        java.time.LocalDate d = java.time.LocalDate.parse(date);
        insererTrie(new Magazine(description,prix,stock, issn, periodicite,d));
    }

    public Article rechercher(String numero){
        for (int i = 0 ; i < nbArticles; i++){
            if (articles[i].getNumero().equals(numero)){
                return articles[i];
            }
        }
        return null;
    }

    public void lister() {
        if (nbArticles == 0) {
            System.out.println("Aucun article en stock.");
            return;
        }
        Article[] articlesTries = new Article[nbArticles];
        System.arraycopy(articles, 0, articlesTries, 0, nbArticles);
        for (int i = 0; i < nbArticles - 1; i++) {
            for (int j = 0; j < nbArticles - i - 1; j++) {
                if (articlesTries[j].nbreExemplaires > articlesTries[j + 1].nbreExemplaires) {
                    Article temp = articlesTries[j];
                    articlesTries[j] = articlesTries[j + 1];
                    articlesTries[j + 1] = temp;
                }
            }
        }
        System.out.println("\n--- Liste des articles (Tri par stock croissant) ---");
        for (int i = 0; i < nbArticles; i++) {
            Article a = articlesTries[i];
            System.out.println(a.toString() + " | Prix actuel : " + a.calculerPrix() + " €");
        }
    }

    public void versFichierDepots(String nomF) {
        try {
            java.io.FileWriter fw = new java.io.FileWriter(nomF);

            for (int i = 0; i < nbBonDepots; i++) {
                fw.write(bonDepots[i].versFichier() + System.lineSeparator());
            }

            fw.close();
            System.out.println("Sauvegarde des dépôts réussie.");
        } catch (java.io.IOException e) {
            System.err.println("Erreur lors de la sauvegarde : " + e.getMessage());
        }
    }

    public void depuisFichierDepots(String nomF) {
        try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(nomF))) {
            String ligne;

            while ((ligne = br.readLine()) != null) {
                int numero = Integer.parseInt(ligne.trim());

                String header = br.readLine();
                String[] parts = header.split(":"); // Découpage selon ":" [cite: 180]

                String tel = parts[0].trim();
                java.time.LocalDate date = java.time.LocalDate.parse(parts[1].trim()); // [cite: 156]
                int nbArticlesDeposes = Integer.parseInt(parts[2].trim());

                BonDepot bd = new BonDepot(tel, 10);

                for (int i = 0; i < nbArticlesDeposes; i++) {
                    String ligneArt = br.readLine();
                    String[] artParts = ligneArt.split(":");
                    int qte = Integer.parseInt(artParts[0].trim());
                    String ref = artParts[1].trim();

                    bd.ajouterLigne(ref, qte); // Ajout de la ligne au bon
                }

                if (nbBonDepots < bonDepots.length) {
                    bonDepots[nbBonDepots++] = bd;
                }
            }
            System.out.println("Chargement des dépôts terminé.");
        } catch (java.io.IOException | NumberFormatException e) {
            System.err.println("Erreur lors du chargement : " + e.getMessage());
        }
    }
}
