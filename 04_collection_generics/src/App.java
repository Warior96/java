import java.util.*;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        // Creare una List con N oggetti di una classe creata da voi.
        // Creare un’altra List vuota,
        // ciclare la prima lista filtrando elementi in base a criterio scelto da voi
        // e inserire gli elementi nella seconda lista

        List<Pc> pcList = new ArrayList<Pc>();
        pcList.add(new Pc("Acer", "Aspire", 1999, 13.5, 499.99));
        pcList.add(new Pc("Lenovo", "Ideapad", 2019, 15.6, 600));
        pcList.add(new Pc("Asus", "Vivobook", 2024, 16.2, 890.50));

        Iterator<Pc> pcs = pcList.iterator();
        System.out.println("Lista di pc: ");
        while (pcs.hasNext()) {
            Pc pc = pcs.next();
            System.out.println(pc);
        }

        List<Pc> pcList2 = new ArrayList<Pc>();

        for (Pc pc : pcList) {
            if (pc.getYear() > 2000) {
                pcList2.add(pc);
            }
        }

        System.out.println("Lista di pc successivi al 2000: ");
        for (Pc pc2 : pcList2) {
            System.out.println(pc2);
        }

        // 2- Creare una Set che contenga degli oggetti di una classe creata da voi che
        // non ammetta ripetizioni ( sovrascrivendo i metodi equals e hashcode )
        Set<VideoGame> videoGames = Set.of(
                new VideoGame("Super Mario Bros", "Platform", 4.9, 1985),
                new VideoGame("Sonic The Hedgehog", "Platform", 4.8, 1991),
                new VideoGame("Age of Empires", "Strategy", 5.0, 1997),
                new VideoGame("The Legend of Zelda: Breath of the Wild", "Adventure", 3.9, 2017),
                new VideoGame("Kingdom Come Deliverance", "Action RPG", 3.5, 2018)
        // new VideoGame("Kingdom Come Deliverance", "Action RPG", 3.5, 2018)
        );

        System.out.println("Set di videogiochi: ");
        for (VideoGame videoGame : videoGames) {
            System.out.println(videoGame);
        }

        // 3- Creare una mappa con degli oggetti, chiedere all’utente di inserire una
        // chiave e provare a cercare l’oggetto corrispondente nella mappa
        // Map con key classWrapper
        Map<Integer, VideoGame> videoGamesMap = new HashMap<>();
        // Integer key = new Integer();
        videoGamesMap.put(1, new VideoGame("Super Mario Bros", "Platform", 4.9, 1985));
        videoGamesMap.put(2, new VideoGame("The Legend of Zelda: Ocarina of Time", "Action-adventure", 4.8, 1998));
        videoGamesMap.put(3, new VideoGame("Minecraft", "Sandbox", 4.7, 2011));
        videoGamesMap.put(4, new VideoGame("The Legend of Zelda: Breath of the Wild", "Adventure", 3.9, 2017));
        videoGamesMap.put(5, new VideoGame("Kingdom Come Deliverance", "Action RPG", 3.5, 2018));
        videoGamesMap.put(6, new VideoGame("Age of Empires", "Strategy", 5.0, 1997));
        videoGamesMap.put(7, new VideoGame("Sonic The Hedgehog", "Platform", 4.8, 1991));

        System.out.println("Map di videogiochi: ");
        for (Map.Entry<Integer, VideoGame> entry : videoGamesMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Inserisci chiave del videogame: ");
        int key = scanner.nextInt();
        // scanner.close();
        boolean hasKey = videoGamesMap.containsKey(key);
        if (hasKey) {
            System.out.println(videoGamesMap.get(key));
        } else {
            System.out.println("Chiave non trovata");
        }

        // Map con key Class personalizzata
        Map<VideoGameId, VideoGame> videoGamesMapId = new HashMap<>();
        VideoGameId id1 = new VideoGameId("ABC123");
        videoGamesMapId.put(id1, new VideoGame("Super Mario Bros", "Platform", 4.9, 1985));
        VideoGameId id2 = new VideoGameId("DEF456");
        videoGamesMapId.put(id2, new VideoGame("The Legend of Zelda: Ocarina of Time", "Action-adventure", 4.8, 1998));
        VideoGameId id3 = new VideoGameId("GHI789");
        videoGamesMapId.put(id3, new VideoGame("Minecraft", "Sandbox", 4.7, 2011));
        VideoGameId id4 = new VideoGameId("JKL012");
        videoGamesMapId.put(id4, new VideoGame("The Legend of Zelda: Breath of the Wild", "Adventure", 3.9, 2017));
        VideoGameId id5 = new VideoGameId("MNO345");
        videoGamesMapId.put(id5, new VideoGame("Kingdom Come Deliverance", "Action RPG", 3.5, 2018));
        VideoGameId id6 = new VideoGameId("PQR678");
        videoGamesMapId.put(id6, new VideoGame("Age of Empires", "Strategy", 5.0, 1997));
        VideoGameId id7 = new VideoGameId("STU901");
        videoGamesMapId.put(id7, new VideoGame("Sonic The Hedgehog", "Platform", 4.8, 1991));

        System.out.println("Map di videogiochi con key personalizzata: ");
        for (Map.Entry<VideoGameId, VideoGame> entry : videoGamesMapId.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        // 4- Scrivere un programma Java per aggiornare un elemento della lista
        // specifico in base al suo indice. Esempio, create una lista di persone,
        // chiedete all’utente quale persona vuole modificare, chiedete i dati e
        // aggiornate quell’elemento della lista

        Map<JerseyNumber, Player> milan = new HashMap<>();
        JerseyNumber jerseyNumber33 = new JerseyNumber(33);
        milan.put(jerseyNumber33, new Player("Paolo", "Maldini", "Milan", "Defender", 12, 28));
        JerseyNumber jerseyNumber7 = new JerseyNumber(7);
        milan.put(jerseyNumber7, new Player("Andrij", "Shevchenko", "Milan", "Striker", 100, 31));
        JerseyNumber jerseyNumber8 = new JerseyNumber(8);
        milan.put(jerseyNumber8, new Player("Ringhio", "Gattuso", "Milan", "Midfielder", 9, 32));
        JerseyNumber jerseyNumber9 = new JerseyNumber(9);
        milan.put(jerseyNumber9, new Player("Pippo", "Inzaghi", "Milan", "Striker", 102, 26));
        JerseyNumber jerseyNumber10 = new JerseyNumber(10);
        milan.put(jerseyNumber10, new Player("Lionel", "Messi", "Miami", "Striker", 89, 30));

        System.out.println("Giocatori del Milan: ");
        for (Map.Entry<JerseyNumber, Player> entry : milan.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("Inserisci il numero di maglia del giocatore da modificare: ");
        int keyMilan = scanner.nextInt();
        JerseyNumber jerseyNumber = new JerseyNumber(keyMilan);
        boolean hasKeyMilan = milan.containsKey(jerseyNumber);
        if (hasKeyMilan) {
            System.out.println("Stai modificando il giocatore: " + milan.get(jerseyNumber));
            System.out.println("Inserisci il nuovo nome del giocatore: ");
            String name = scanner.next();
            milan.get(jerseyNumber).setName(name);
            System.out.println("Inserisci il nuovo cognome del giocatore: ");
            String surname = scanner.next();
            milan.get(jerseyNumber).setSurname(surname);
            System.out.println("Inserisci il nuovo team del giocatore: ");
            String team = scanner.next();
            milan.get(jerseyNumber).setTeam(team);
            System.out.println("Inserisci la nuova posizione del giocatore: ");
            String position = scanner.next();
            milan.get(jerseyNumber).setPosition(position);
            System.out.println("Inserisci il nuovo score del giocatore: ");
            int score = scanner.nextInt();
            milan.get(jerseyNumber).setScore(score);
            System.out.println("Inserisci l'età del giocatore: ");
            int age = scanner.nextInt();
            milan.get(jerseyNumber).setAge(age);
            System.out.println("Giocatore modificato: " + milan.get(jerseyNumber));

        } else {
            System.out.println("Chiave non trovata");
        }
        // scanner.close();

        System.out.println("Giocatori del Milan: ");
        for (Map.Entry<JerseyNumber, Player> entry : milan.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        // 5- Scrivere un programma che dichiari una mappa con chiave di tipo string e
        // oggetto a vostra discrezione che prenda in input dei valori, crei un oggetto
        // e aggiunga l’oggetto alla mappa. Dopo provare a rimuovere l’oggetto e cercare
        // nuovamente l’oggetto nella mappa

        Map<String, Player> players = new HashMap<>();

        System.out.println("Crea il tuo giocatore");
        System.out.println("Inserisci il nuovo nome del giocatore: ");
        String keyString = scanner.next();
        String name = keyString;
        System.out.println("Inserisci il nuovo cognome del giocatore: ");
        String surname = scanner.next();
        System.out.println("Inserisci il nuovo team del giocatore: ");
        String team = scanner.next();
        System.out.println("Inserisci la nuova posizione del giocatore: ");
        String position = scanner.next();
        System.out.println("Inserisci il nuovo score del giocatore: ");
        int score = scanner.nextInt();
        System.out.println("Inserisci l'età del giocatore: ");
        int age = scanner.nextInt();

        Player player = new Player(name, surname, team, position, score, age);
        players.put(keyString, player);
        System.out.println("Giocatore aggiunto: " + players.get(keyString));

        System.out.println("Vuoi rimuovere il giocatore " + players.get(keyString) + "? (si/no): ");
        String answer = scanner.next();
        answer = answer.toLowerCase();
        if (answer.equals("si")) {
            players.remove(keyString);
            System.out.println("Giocatore rimosso");
        } else {
            System.out.println("Giocatore non rimosso: " + players.get(keyString));
        }

        boolean hasKeyplayer = players.containsKey(keyString);
        if (hasKeyplayer) {
            System.out.println("Giocatore trovato: " + players.get(keyString));
        } else {
            System.out.println("Giocatore non trovato");
        }

        System.out.println("Giocatori: ");
        for (Map.Entry<String, Player> entry : players.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        // scanner.close();

        // 6- Scrivere un programma che crei una lista di elementi e che ne rimuova i
        // duplicati

        List<Subject> subjects = new ArrayList<>();

        System.out.println("Scrivi le materie che vuoi studiare nel tuo corso: ");
        System.out.println("Scrivi la prima materia: ");
        String subject1 = scanner.next();
        System.out.println("Scrivi la seconda materia: ");
        String subject2 = scanner.next();
        System.out.println("Scrivi la terza materia: ");
        String subject3 = scanner.next();

        subjects.add(new Subject(subject1));
        subjects.add(new Subject(subject2));
        subjects.add(new Subject(subject3));

        Set<Subject> uniqueSubjects = new HashSet<>(subjects);
        subjects.clear();
        subjects.addAll(uniqueSubjects);

        System.out.println("Materie del tuo corso: ");
        for (Subject subject : subjects) {
            System.out.println(subject);
        }

        scanner.close();

        // 7- Scrivere una classe generica che può accettare qualsiasi tipo di dato
        Pair<Integer, String> pair = new Pair<>(1, "Primo valore");
        System.out.println(pair);

        // 8- Scrivere un metodo generico
        Map<Integer, String> map = Pair.createMap(1, "Primo valore");
        System.out.println(map);

    }
}
