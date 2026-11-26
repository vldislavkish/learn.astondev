package lesson_4.task_1;

class Bowl {
    private int bowlLevel;

    public void setBowlLevel(int bowlLevel) {
        if (bowlLevel >= 0) {
            this.bowlLevel = bowlLevel;
        } else {
            System.out.printf("Наполняемость миски не может быть равна %d%n", bowlLevel);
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