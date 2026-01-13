package org.example.controller;

import org.example.service.HungerGamesService;
import java.util.Scanner;

public class HungerGamesController {
    private final HungerGamesService service;

    //creeaza instanta service
    public HungerGamesController() {
        this.service = new HungerGamesService();
    }


    public void run() {
        // Cerinta 1: Load & Print
        System.out.println("--- TASK 1 ---");
        service.loadData();
        service.printAllTributes();

        // Cerinta 2: Filter Input
        System.out.println("\n--- TASK 2 ---");
        Scanner scanner = new Scanner(System.in); //pregatim citirea
        System.out.print("Input district: ");
        if (scanner.hasNextInt()) {     //verif daca userul a introdus
            int d = scanner.nextInt();  //citim nr
            service.filterByDistrict(d); //trimitem catre service
        }

        // Cerinta 3 & 4: Sort & Write
        System.out.println("\n--- TASK 3 & 4 ---");
        service.getSortedTributes().forEach(System.out::println); // Printam doar sa vedem
        service.writeSortedTributesToFile();

        // Cerinta 5: Calc Points
        System.out.println("\n--- TASK 5 ---");
        service.calculateEventPoints();

        // Cerinta 6: Ranking
        System.out.println("\n--- TASK 6 ---");
        service.printTop5Ranking();

        // Cerinta 7: Report
        System.out.println("\n--- TASK 7 ---");
        service.generateReport();
    }
}
