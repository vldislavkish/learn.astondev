package lesson_4.task_1;

class Bowl {
    private int bowlLevel;

    public void decreaseFood(int foodLevel) {
        if (foodLevel > 0) {
            this.bowlLevel -= foodLevel;
        } else {
            System.out.println("Недопустимое кол-во еды");
        }
    }

    public int getBowlLevel() {
        return bowlLevel;
    }

    public void addFood(int foodLevel) {
        if (foodLevel > 0) {
            this.bowlLevel += foodLevel;
        } else {
            System.out.println("Недопустимое кол-во еды");
        }
    }
}