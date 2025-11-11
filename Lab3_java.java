// ===== ФАЙЛ 1: Clothing.java =====

/**
 * Клас, що представляє одяг з основними характеристиками.
 * Варіант 4
 */
public class Lab3_java {

    private String type;        // Тип одягу (сорочка, штани, куртка)
    private String size;        // Розмір (S, M, L, XL)
    private String color;       // Колір
    private String brand;       // Бренд
    private double price;       // Ціна в гривнях

    /**
     * Конструктор з параметрами
     */
    public Lab3_java(String type, String size, String color,
                     String brand, double price) {
        this.type = type;
        this.size = size;
        this.color = color;
        this.brand = brand;
        this.price = price;
    }

    // Гетери
    public String getType() {
        return type;
    }

    public String getSize() {
        return size;
    }

    public String getColor() {
        return color;
    }

    public String getBrand() {
        return brand;
    }

    public double getPrice() {
        return price;
    }

    // Сетери
    public void setType(String type) {
        this.type = type;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Метод toString() для виведення інформації об об'єкті
     */
    @Override
    public String toString() {
        return String.format(
                "Clothing{type='%s', size='%s', color='%s', brand='%s', price=%.2f}",
                type, size, color, brand, price
        );
    }

    /**
     * Метод equals() для порівняння об'єктів
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Lab3_java other = (Lab3_java) obj;
        return type.equals(other.type) &&
                size.equals(other.size) &&
                color.equals(other.color) &&
                brand.equals(other.brand) &&
                Double.compare(price, other.price) == 0;
    }
}

