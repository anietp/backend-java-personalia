import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

String name;
int age;
String email;
String address;
String phone;
double height;
double weight;
LocalDate birthday;

Scanner sc = new Scanner(System.in);

public void main(String[] args) {
    printMenu();

    setName();
    setAge();
    setEmail();
    setAddress();
    setPhone();
    setHeight();
    setWeight();
    setBirthday();

    printProfile();
    System.out.println("Afsluiten. Tot ziens!");
}

public void printMenu() {
    System.out.println("======================================");
    System.out.println("Welkom bij de profiel app");
    System.out.println("Deze app zal het volgende uitvoeren:");
    System.out.println(" 1  - Vul naam in");
    System.out.println(" 2  - Vul leeftijd in");
    System.out.println(" 3  - Vul email in");
    System.out.println(" 4  - Vul je adres in");
    System.out.println(" 5  - Vul je telefoonnummer in");
    System.out.println(" 6  - Vul lengte in (cm)");
    System.out.println(" 7  - Vul gewicht in (kg)");
    System.out.println(" 8  - Vul je geboortedatum in");
}

public void printProfile() {
    System.out.println();
    System.out.println("----- PROFIEL -----");
    System.out.println("Naam: " + name);
    System.out.println("Leeftijd: " + age);
    System.out.println("Email: " + email);
    System.out.println("Adres: " + address);
    System.out.println("Telefoonnummer: " + phone);
    System.out.println("Lengte: " + height);
    System.out.println("Gewicht: " + weight);
    System.out.println("BMI: " +  calculateBMI());
    System.out.println("Geboortedatum: " + birthday);

    System.out.println("-------------------");
}

public double calculateBMI() {
    double heightInMeters = height / 100;
    double resultBMI = weight / (heightInMeters * heightInMeters);
    return resultBMI;
}

public void setName() {
    System.out.println("Voer je volledige naam in: ");
    String input = sc.nextLine().trim();
    name = input;
    System.out.println("Naam opgeslagen: " + name);
}

public void setAge() {
    System.out.println("Voer je leeftijd in: ");
    int input = sc.nextInt();

    // https://medium.com/@bilsinak/javas-nextint-issue-with-strings-7d5bdb4bd7b2
    sc.nextLine(); // verwerkt de achtergebleven Enter

    age = input;
    System.out.println("Leeftijd opgeslagen: " + age);
}

public void setEmail() {
    System.out.println("Voer je email in: ");
    String input = sc.nextLine().trim();
    email = input;
    System.out.println("Email opgeslagen: " + email);
}

public void setAddress() {
    System.out.println("Voer je adres in: ");
    String input = sc.nextLine().trim();
    address = input;
    System.out.println("Adres opgeslagen: " + address);
}

public void setPhone() {
    System.out.println("Voer je telefoonnummer in: ");
    String input = sc.nextLine().trim();
    phone = input;
    System.out.println("Telefoonnummer opgeslage: " + phone);
}

public void setHeight() {
    System.out.println("Voer je lengte in: ");
    double input = sc.nextDouble();

    sc.nextLine(); // verwerkt de achtergebleven Enter

    height = input;
    System.out.println("Lengte opgeslagen: " + height);
}

public void setWeight() {
    System.out.println("Voer je gewicht in: ");
    double input = sc.nextDouble();

    sc.nextLine(); // verwerkt de achtergebleven Enter

    weight = input;
    System.out.println("Gewicht opgeslagen: " + weight);
}

// https://www.baeldung.com/java-scanner-read-date
public void setBirthday() {
    System.out.println("Voer geboortedatum in (jjjj-mm-dd): ");
    String input = sc.next();

    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    birthday = LocalDate.parse(input, formatter);
    System.out.println("Geboortedatum opgeslagen: " + birthday);
}






