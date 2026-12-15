
package readingplatform;

import java.util.List;
import java.util.Scanner;

import digitalreading.ReadingItem;
import digitalreading.PlanType;
import digitalreading.AudioStory;
import digitalreading.PictureBook;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ReadingPlatform platform =
                new ReadingPlatform(PlanType.FREE);

        seedSampleData(platform);

        boolean running = true;

        while (running) {

            System.out.println("\n=== PLATFORMA DIXHITALE E LEXIMIT ===");

            System.out.println("Plani aktual: "
                    + platform.getCurrentPlan()
                    + " | Pikët totale: "
                    + platform.getTotalPoints());

            System.out.println("1. Kërko ose listo artikujt e katalogut");
            System.out.println("2. Zgjidh ose përmirëso planin e abonimit");
            System.out.println("3. Lexo / përfundo një artikull për të fituar pikë");
            System.out.println("4. Shiko pikët e fituara dhe artikujt e përfunduar");
            System.out.println("5. Shto një libër me figura ose tregim audio të ri");
            System.out.println("0. Dil");

            int choice = readInt(scanner, "Zgjidhni një veprim: ");

            switch (choice) {

                case 1:

                    System.out.print("Shkruani fjalë kyçe (ose lini bosh për t'i listuar të gjitha): ");

                    String keyword = scanner.nextLine();

                    List<ReadingItem> items = keyword.isBlank()
                            ? platform.getAllItems()
                            : platform.searchByKeyword(keyword);

                    if (items.isEmpty()) {
                        System.out.println("Nuk u gjet asnjë artikull.");
                    } else {
                        for (ReadingItem item : items) {
                            System.out.println("- " + item.getSummary());
                        }
                    }

                    break;

                case 2:

                    System.out.println("Zgjidhni planin:");
                    System.out.println("1. FREE ($0.00/muaj - deri në 2 artikuj)");
                    System.out.println("2. BASIC ($4.99/muaj - deri në 5 artikuj)");
                    System.out.println("3. UNLIMITED ($9.99/muaj - artikuj të pakufizuar)");

                    int planChoice = readInt(scanner, "Zgjedhja juaj: ");

                    if (planChoice == 1) {
                        platform.setCurrentPlan(PlanType.FREE);
                    } else if (planChoice == 2) {
                        platform.setCurrentPlan(PlanType.BASIC);
                    } else if (planChoice == 3) {
                        platform.setCurrentPlan(PlanType.UNLIMITED);
                    } else {
                        System.out.println("Zgjedhje e pavlefshme.");
                    }

                    break;

                case 3:

                    System.out.print("Jepni ID-në e artikullit që dëshironi të lexoni: ");

                    String readId = scanner.nextLine();

                    System.out.println(platform.readItem(readId));

                    break;

                case 4:

                    System.out.println("Pikët totale të fituara: "
                            + platform.getTotalPoints());

                    List<ReadingItem> completed =
                            platform.getCompletedItems();

                    if (completed.isEmpty()) {
                        System.out.println("Nuk keni përfunduar ende asnjë artikull.");
                    } else {
                        System.out.println("Artikujt e përfunduar ("
                                + completed.size() + "):");

                        for (ReadingItem item : completed) {
                            System.out.println("- " + item.getSummary());
                        }
                    }

                    break;

                case 5:

                    int type = readInt(scanner,
                            "Lloji (1 = Libër me figura, 2 = Tregim audio): ");

                    System.out.print("ID: ");
                    String id = scanner.nextLine();

                    System.out.print("Titulli: ");
                    String title = scanner.nextLine();

                    System.out.print("Autori: ");
                    String author = scanner.nextLine();

                    int minutes = readInt(scanner,
                            "Kohëzgjatja (minuta): ");

                    if (type == 1) {

                        int pages = readInt(scanner,
                                "Numri i faqeve: ");

                        platform.addItem(
                                new PictureBook(id, title, author, minutes, pages)
                        );

                    } else if (type == 2) {

                        System.out.print("Emri i tregimtarit: ");
                        String narrator = scanner.nextLine();

                        platform.addItem(
                                new AudioStory(id, title, author, minutes, narrator)
                        );

                    } else {
                        System.out.println("Lloj i pavlefshëm.");
                    }

                    break;

                case 0:

                    running = false;
                    System.out.println("Mirupafshim!");

                    break;

                default:

                    System.out.println("Veprim i pavlefshëm. Provoni përsëri.");
            }
        }

        scanner.close();
    }

    private static int readInt(Scanner scanner, String prompt) {

        while (true) {

            System.out.print(prompt);

            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(
                        "Gabim: Ju lutem shkruani një numër të vlefshëm."
                );
            }
        }
    }

    private static void seedSampleData(ReadingPlatform platform) {

        platform.addItem(
                new PictureBook("PB1", "Princi i Vogël",
                        "Antoine de Saint-Exupéry", 45, 96)
        );

        platform.addItem(
                new PictureBook("PB2", "Aventurat në Pyll",
                        "Arben Hoxha", 20, 32)
        );

        platform.addItem(
                new AudioStory("AS1", "Legjenda e Rozafës",
                        "Mitush Kuteli", 25, "Dritan Boriçi")
        );

        platform.addItem(
                new AudioStory("AS2", "Udhëtimi drejt Hënës",
                        "Jules Verne", 40, "Elira Kola")
        );
    }
}

