package org.example.service;

import org.example.model.*;
import org.example.repository.HungerGamesRepository;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class HungerGamesService {
    private List<Tribut> tributes;
    private List<Event> events;
    private List<Gift> gifts;
    private final HungerGamesRepository repository;

    public HungerGamesService() {
        this.repository = new HungerGamesRepository();
    }

    // 1. Incarcarea datelor
    public void loadData() {
        this.tributes = repository.loadTributes("tributes.json");
        this.events = repository.loadEvents("events.json");
        this.gifts = repository.loadGifts("gifts.json");

        System.out.println("Tributes loaded: " + tributes.size());
        System.out.println("Events loaded: " + events.size());
        System.out.println("Gifts loaded: " + gifts.size());
    }

    public void printAllTributes() {
        for (Tribut t : tributes) {
            System.out.println(t);
        }
    }

    // 2. Filtrare [cite: 130]
    public void filterByDistrict(int district) {
        System.out.println("Filter results (District " + district + ", ALIVE):");
        tributes.stream()
                .filter(t -> t.getDistrict() == district && t.getStatus() == Status.ALIVE)
                .forEach(System.out::println); //pt fiecare element care a trecut de filtru il afisam
    }

    // 3. Sortare [cite: 138]
    public List<Tribut> getSortedTributes() {
        return tributes.stream()
                .sorted(Comparator.comparingInt(Tribut::getSkillLevel).reversed() // Descending skill
                        .thenComparing(Tribut::getName)) // Ascending name
                .collect(Collectors.toList()); //pune rez sortate in lista noua
    }

    // 4. Scriere in fisier [cite: 171]
    public void writeSortedTributesToFile() {
        List<Tribut> sorted = getSortedTributes();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("tributes_sorted.txt"))) {
            for (Tribut t : sorted) {
                writer.write(t.toString());
                writer.newLine();
            }
            System.out.println("Fisierul tributes_sorted.txt a fost creat.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // 5. Calcul puncte evenimente [cite: 174]
    public void calculateEventPoints() {
        int limit = Math.min(5, events.size());
        for (int i = 0; i < limit; i++) {
            Event e = events.get(i);
            int computed = 0;
            switch (e.getType()) {
                case FOUND_SUPPLIES: computed = e.getPoints() + (2 * e.getDay()); break;
                case INJURED: computed = e.getPoints() - e.getDay(); break;
                case ATTACK: computed = (e.getPoints() * 2) + e.getDay(); break;
                case HELPED_ALLY: computed = e.getPoints() + 5; break;
                case SPONSORED: computed = e.getPoints() + 10; break;
            }
            System.out.println("Event " + e.getId() + " -> rawPoints=" + e.getPoints() + " -> computedPoints=" + computed);
        }
    }

    // 6. Ranking (Complex) [cite: 189]
    public void printTop5Ranking() {
        Map<Integer, Integer> scores = new HashMap<>();

        // Initializam cu 0
        for(Tribut t : tributes) scores.put(t.getId(), 0);

        // Adaugam puncte din events (recalculam logica de mai sus pentru toate)
        for (Event e : events) {
            int points = 0;
            switch (e.getType()) {
                case FOUND_SUPPLIES: points = e.getPoints() + (2 * e.getDay()); break;
                case INJURED: points = e.getPoints() - e.getDay(); break;
                case ATTACK: points = (e.getPoints() * 2) + e.getDay(); break;
                case HELPED_ALLY: points = e.getPoints() + 5; break;
                case SPONSORED: points = e.getPoints() + 10; break;
            }
            scores.put(e.getTributeId(), scores.getOrDefault(e.getTributeId(), 0) + points);
        }

        // Adaugam puncte din cadouri
        for (Gift g : gifts) {
            scores.put(g.getTributeId(), scores.getOrDefault(g.getTributeId(), 0) + g.getValue());
        }

        // Sortam si afisam Top 5
        System.out.println("Top 5 Tributes:");
        tributes.stream()
                .sorted((t1, t2) -> {
                    int score1 = scores.get(t1.getId());
                    int score2 = scores.get(t2.getId());
                    if (score1 != score2) return Integer.compare(score2, score1); // Descending score
                    return t1.getName().compareTo(t2.getName()); // Ascending name
                })
                .limit(5)
                .forEach(t -> System.out.println(t.getName() + " -> " + scores.get(t.getId())));
    }

    // 7. Raport final [cite: 202]
    public void generateReport() {
        Map<EventTyp, Integer> counts = new HashMap<>();
        for (Event e : events) {
            counts.put(e.getType(), counts.getOrDefault(e.getType(), 0) + 1);
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("arena_report.txt"))) {
            for (Map.Entry<EventTyp, Integer> entry : counts.entrySet()) {
                writer.write(entry.getKey() + " -> " + entry.getValue());
                writer.newLine();
            }
            System.out.println("Fisierul arena_report.txt a fost creat.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}