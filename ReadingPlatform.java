
import java.util.ArrayList;
import java.util.Iterator;

public class ReadingPlatform {

    private ArrayList<ReadingItem> catalog;
    private PlanType activePlan;
    private int totalPoints;
    private int completedItems;

    public ReadingPlatform(PlanType activePlan) {
        this.catalog = new ArrayList<>();
        this.activePlan = activePlan;
        this.totalPoints = 0;
        this.completedItems = 0;
    }

    public void addItem(ReadingItem item) {
        if (item == null) {
            System.out.println("Artikulli nuk eshte valid!");
            return;
        }

        catalog.add(item);
        System.out.println("Artikulli u shtua me sukses!");
    }

    public void removeItem(int id) {
        Iterator<ReadingItem> iterator = catalog.iterator();

        while (iterator.hasNext()) {
            ReadingItem item = iterator.next();

            if (item.getId() == id) {
                if (item.isRead()) {
                    completedItems--;
                    totalPoints -= item.calculatePoints();
                }

                iterator.remove();
                System.out.println("Artikulli u hoq me sukses!");
                return;
            }
        }

        System.out.println("Artikulli nuk u gjet!");
    }

    public void displayCatalog() {
        if (catalog.isEmpty()) {
            System.out.println("Katalogu eshte bosh!");
            return;
        }

        System.out.println("----- KATALOGU I LEXIMIT -----");

        for (ReadingItem item : catalog) {
            System.out.println(item);
        }
    }

    public ReadingItem searchItem(String title) {
        if (title == null) {
            return null;
        }

        for (ReadingItem item : catalog) {
            if (item.getTitle().equalsIgnoreCase(title)) {
                return item;
            }
        }

        return null;
    }

    public void changePlan(PlanType newPlan) {
        if (newPlan == null) {
            System.out.println("Plani nuk eshte valid!");
            return;
        }

        activePlan = newPlan;

        System.out.println("Plani u ndryshua me sukses!");
        System.out.println("Plani aktual: " + activePlan);
    }

    public void completeItem(int id) {
        ReadingItem item = null;

        for (ReadingItem current : catalog) {
            if (current.getId() == id) {
                item = current;
                break;
            }
        }

        if (item == null) {
            System.out.println("Artikulli nuk u gjet!");
            return;
        }

        if (item.isRead()) {
            System.out.println("Ky artikull eshte perfunduar me pare!");
            return;
        }

        if (activePlan == null) {
            System.out.println("Nuk keni nje plan aktiv!");
            return;
        }

        if (completedItems >= activePlan.getMaxItems()) {
            System.out.println("Keni arritur kufirin e artikujve!");
            return;
        }

        item.markAsRead();

        int points = item.calculatePoints();

        totalPoints += points;
        completedItems++;

        System.out.println("Artikulli u perfundua me sukses!");
        System.out.println("Piket e fituara: " + points);
    }

    public void displayProgress() {
        System.out.println("----- PROGRESI I LEXUESIT -----");
        System.out.println("Plani aktiv: " + activePlan);
        System.out.println("Artikuj te perfunduar: " + completedItems);
        System.out.println("Pike totale: " + totalPoints);
    }

    public int getTotalPoints() {
        return totalPoints;
    }

    public int getCompletedItems() {
        return completedItems;
    }

    public PlanType getActivePlan() {
        return activePlan;
    }

    public ArrayList<ReadingItem> getCatalog() {
        return new ArrayList<>(catalog);
    }
}
