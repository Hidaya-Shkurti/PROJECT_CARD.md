package readingplatform;

import java.util.ArrayList;
import java.util.List;
import digitalreading.ReadingItem;
import digitalreading.PlanType;

public class ReadingPlatform {

    private List<ReadingItem> catalog;
    private PlanType currentPlan;
    private int totalPoints;

    public ReadingPlatform(PlanType currentPlan) {
        this.catalog = new ArrayList<>();
        this.currentPlan = currentPlan;
        this.totalPoints = 0;
    }

    public void addItem(ReadingItem item) {
        if (item == null) {
            System.out.println("Artikulli nuk eshte valid!");
            return;
        }

        for (ReadingItem existing : catalog) {
            if (existing.getId() == item.getId()) {
                System.out.println("Artikulli ekziston ne katalog!");
                return;
            }
        }

        catalog.add(item);
        System.out.println("Artikulli u shtua me sukses!");
    }

    public List<ReadingItem> searchByKeyword(String keyword) {
        List<ReadingItem> results = new ArrayList<>();

        if (keyword == null || keyword.trim().isEmpty()) {
            return results;
        }

        String search = keyword.trim().toLowerCase();

        for (ReadingItem item : catalog) {
            if (item.getTitle().toLowerCase().contains(search)
                    || item.getAuthor().toLowerCase().contains(search)) {
                results.add(item);
            }
        }

        return results;
    }

    public List<ReadingItem> getAllItems() {
        return new ArrayList<>(catalog);
    }

    public List<ReadingItem> getCompletedItems() {
        List<ReadingItem> completed = new ArrayList<>();

        for (ReadingItem item : catalog) {
            if (item.isRead()) {
                completed.add(item);
            }
        }

        return completed;
    }

    public void setCurrentPlan(PlanType currentPlan) {
        if (currentPlan == null) {
            System.out.println("Plani nuk eshte valid!");
            return;
        }

        this.currentPlan = currentPlan;
        System.out.println("Plani u ndryshua me sukses!");
    }

    public boolean readItem(int itemId) {
        ReadingItem selectedItem = null;

        for (ReadingItem item : catalog) {
            if (item.getId() == itemId) {
                selectedItem = item;
                break;
            }
        }

        if (selectedItem == null) {
            System.out.println("Artikulli nuk u gjet!");
            return false;
        }

        if (selectedItem.isRead()) {
            System.out.println("Artikulli eshte lexuar me pare!");
            return false;
        }

        if (currentPlan == null) {
            System.out.println("Nuk keni plan aktiv!");
            return false;
        }

        if (getCompletedItems().size() >= currentPlan.getMaxItemsAllowed()) {
            System.out.println("Keni arritur limitin e planit!");
            return false;
        }

        selectedItem.markAsRead();

        int points = selectedItem.calculatePoints();
        totalPoints += points;

        System.out.println("Artikulli u lexua me sukses!");
        System.out.println("Piket e fituara: " + points);

        return true;
    }

    public int getTotalPoints() {
        return totalPoints;
    }

    public PlanType getCurrentPlan() {
        return currentPlan;
    }
}
