package model;

/**
 * Клас для представлення житлового об'єкта (квартира).
 * Зберігає інформацію про унікальний ідентифікатор,
 * номер квартири, площу, поверх, кількість кімнат та вулицю.
 */
public class House {
    private int id;
    private int apartmentNumber;
    private double area;
    private int floor;
    private int roomsCount;
    private String street;

    /**
     * Конструктор для створення нового об'єкта House.
     * @param id унікальний ідентифікатор
     * @param apartmentNumber номер квартири
     * @param area площа квартири
     * @param floor поверх, на якому розташована квартира
     * @param roomsCount кількість кімнат
     * @param street назва вулиці
     */
    public House(int id, int apartmentNumber, double area, int floor, int roomsCount, String street) {
        this.id = id;
        this.apartmentNumber = apartmentNumber;
        this.area = area;
        this.floor = floor;
        this.roomsCount = roomsCount;
        this.street = street;
    }

/**
 * Встановлює значення відповідного поля об'єкта House.
 * Для кожного поля реалізований окремий сетер з відповідним типом параметра:
 * setId(int id), setApartmentNumber(int apartmentNumber), setArea(double area),
 * setFloor(int floor), setRoomsCount(int roomsCount), setStreet(String street).
 */

    public void setId(int id) { this.id = id; }
    public void setApartmentNumber(int apartmentNumber) { this.apartmentNumber = apartmentNumber; }
    public void setArea(double area) { this.area = area; }
    public void setFloor(int floor) { this.floor = floor; }
    public void setRoomsCount(int roomsCount) { this.roomsCount = roomsCount; }
    public void setStreet(String street) { this.street = street; }


    public int getId() { return id; }
    public int getApartmentNumber() { return apartmentNumber; }
    public double getArea() { return area; }
    public int getFloor() { return floor; }
    public int getRoomsCount() { return roomsCount; }
    public String getStreet() { return street; }

    /**
     * Повертає рядкове представлення об'єкта House.
     * @return рядок з інформацією про квартиру
     */
    @Override
    public String toString() {
        return "House{" +
                "id=" + id +
                ", apartmentNumber=" + apartmentNumber +
                ", area=" + area +
                ", floor=" + floor +
                ", roomsCount=" + roomsCount +
                ", street='" + street + '\'' +
                '}';
    }
}
