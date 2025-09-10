public class GarbageBin {
    private String id;
    private int capacity;
    private int level;

    public GarbageBin(String id, int capacity) {
        this.id = id;
        this.capacity = capacity;
        this.level = 0;
    }

    public String getId() { return id; }
    public int getCapacity() { return capacity; }
    public int getLevel() { return level; }

    public void addGarbage(int amount) {
        if (level + amount <= capacity) {
            level += amount;
        } else {
            level = capacity;
        }
    }

    public void reset() {
        level = 0;
    }

    public int getFillPercentage() {
        return (int) ((double) level / capacity * 100);
    }
}
