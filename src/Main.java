public class Main {
    public static void main(String[] args) {
        // Создаём босса
        Boss boss = new Boss();
        boss.setHealth(1000);
        boss.setDamage(80);
        boss.setDefenseType("Магическая");

        System.out.println(boss.getInfo()); // Выводим информацию о боссе

        // Создаём героев через метод createHeroes
        Hero[] heroes = createHeroes();

        System.out.println("\nГерои:");
        for (Hero hero : heroes) {
            System.out.println(hero.getInfo());
        }
    }

    // Метод для создания 3 героев
    public static Hero[] createHeroes() {
        Hero hero1 = new Hero(300, 30, "Огненная атака");
        Hero hero2 = new Hero(250, 40); // конструктор без способности
        Hero hero3 = new Hero(400, 20, "Лечение");

        Hero[] heroes = {hero1, hero2, hero3};
        return heroes;
    }
}

// ==================== Класс Героя ====================
class Hero {
    private int health;
    private int damage;
    private String superAbility;

    // Конструктор №1 (все поля)
    public Hero(int health, int damage, String superAbility) {
        this.health = health;
        this.damage = damage;
        this.superAbility = superAbility;
    }

    // Конструктор №2 (только здоровье и урон)
    public Hero(int health, int damage) {
        this.health = health;
        this.damage = damage;
        this.superAbility = "Нет способности";
    }

    // Геттеры
    public int getHealth() {
        return health;
    }

    public int getDamage() {
        return damage;
    }

    public String getSuperAbility() {
        return superAbility;
    }

    // Вывод инфы
    public String getInfo() {
        return "Здоровье: " + health +
                " | Урон: " + damage +
                " | Способность: " + superAbility;
    }
}

// ==================== Класс Босса ====================
class Boss {
    private int health;
    private int damage;
    private String defenseType;

    // Геттеры
    public int getHealth() {
        return health;
    }

    public int getDamage() {
        return damage;
    }

    public String getDefenseType() {
        return defenseType;
    }

    // Сеттеры
    public void setHealth(int health) {
        this.health = health;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public void setDefenseType(String defenseType) {
        this.defenseType = defenseType;
    }

    // Вывод инфы
    public String getInfo() {
        return "Босс -> Здоровье: " + health +
                " | Урон: " + damage +
                " | Тип защиты: " + defenseType;
    }
}