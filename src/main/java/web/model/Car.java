package web.model;

public class Car {
    private String model;
    private int age;
    private int horsePower;

    public Car() {
    }

    public Car(String model, int age, int horsePower) {
        this.model = model;
        this.age = age;
        this.horsePower = horsePower;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getHorsePower() {
        return horsePower;
    }

    public void setHorsePower(int horsePower) {
        this.horsePower = horsePower;
    }

    @Override
    public String toString() {
        return "Car{" +
                "model='" + model + '\'' +
                ", age=" + age +
                ", horsePower=" + horsePower +
                '}';
    }
}
