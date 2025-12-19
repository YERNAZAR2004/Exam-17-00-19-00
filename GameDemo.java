public class GameDemo {

    interface GameObject {
        GameObject clone();
    }

    static class Enemy implements GameObject {

        private String type;
        private int health;
        private int damage;
        private String weapon;

        public Enemy(String type, int health, int damage, String weapon) {
            this.type = type;
            this.health = health;
            this.damage = damage;
            this.weapon = weapon;
        }

        public Enemy(Enemy enemy) {
            this.type = enemy.type;
            this.health = enemy.health;
            this.damage = enemy.damage;
            this.weapon = enemy.weapon;
        }

        @Override
        public GameObject clone() {
            return new Enemy(this);
        }

        public void setHealth(int health) {
            this.health = health;
        }

        public void setDamage(int damage) {
            this.damage = damage;
        }

        public void showInfo() {
            System.out.println(
                    "Type: " + type +
                            ", Health: " + health +
                            ", Damage: " + damage +
                            ", Weapon: " + weapon
            );
        }
    }

    public static void main(String[] args) {

        Enemy prototype = new Enemy("Orc", 100, 20, "Axe");

        Enemy enemy1 = (Enemy) prototype.clone();
        enemy1.setHealth(150);

        Enemy enemy2 = (Enemy) prototype.clone();
        enemy2.setDamage(30);

        Enemy enemy3 = (Enemy) prototype.clone();
        enemy3.setHealth(200);
        enemy3.setDamage(40);

        prototype.showInfo();
        enemy1.showInfo();
        enemy2.showInfo();
        enemy3.showInfo();
    }
}