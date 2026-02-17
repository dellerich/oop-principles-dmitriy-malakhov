import com.company.details.Engine;
import com.company.professions.Driver;
import com.company.vehicles.Car;
import com.company.vehicles.Lorry;
import com.company.vehicles.SportCar;
import com.company.university.Student;
import com.company.university.Aspirant;
import com.company.figure.Circle;
import com.company.figure.Rectangle;
import com.company.figure.Shape;


public class Main {
    public static void main(String[] args) {
        System.out.println("Task 1");
        Engine engine = new Engine(178.4, "Ford");

        Driver driver = new Driver("Иванов И. И.", 3);

        Car car = new Car("Ford Mustang", "Седан", 195.5, driver, engine);
        System.out.println(car);
        car.start();
        car.turnLeft();
        car.turnLeft();
        car.stop();

        System.out.println();
        System.out.println("Машина 2");
        Engine engine2 = new Engine(300.9, "Volvo");
        Driver driver2 = new Driver("Мурзин М. А", 15);
        Car lorry = new Lorry("Volvo FH", "Грузовой", 8000, driver2, engine2, 20.4);
        System.out.println(lorry);
        lorry.start();
        lorry.turnLeft();
        lorry.stop();

        System.out.println();
        System.out.println("Машина 3");
        Engine engine3 = new Engine(500.0, "Nissan");
        Driver driver3 = new Driver("Волочко В. В", 10);
        Car sportcar = new SportCar("Nissan GTR", "Спорткар", 3000, driver3, engine3, 250);
        System.out.println(sportcar);
        sportcar.start();
        sportcar.turnLeft();
        sportcar.turnRight();
        sportcar.stop();


        System.out.println("\nTask 2");
        Student[] students = new Student[5];

        students[0] = new Student("Андрей", "Щеглов", "45г", 4.0);
        students[1] = new Student("Евгений", "Пальманов", "34ф", 5.0);
        students[2] = new Aspirant("Мария", "Самойлова", "34мф", 5.0, "Анализ студентов на Java");
        students[3] = new Aspirant("Дмитрий", "Хорошёв", "35мпа", 4.5, "Искусственный интелект");
        students[4] = new Student("Сергей", "Опаец", "4а", 3.5);

        for (Student student : students) {
            System.out.println("Средняя оценка у " + student.getFirstName() + " " + student.getLastName() + " " + student.getAverageMark()
                    + " и стипендия будет: " + student.getScholarship() + " рублей.");
        }

        System.out.println("\nTask 3");
        Shape[] figures = new Shape[4];

        figures[0] = new Circle("коричневый", 1, 2);
        figures[1] = new Rectangle("красный", 1, 2, 5,3);
        figures[2] = new Circle("синий", 4, 8);
        figures[3] = new Rectangle("фиолетовый", 1 , 3 , 6, 7);

        for (Shape figure : figures) {
            figure.draw();
        }
    }
}
