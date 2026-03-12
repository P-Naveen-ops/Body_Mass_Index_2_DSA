import java.util.*;

class Person {
    String name;
    double weight;
    double height;
    double bmi;

    Person(String name, double weight, double height) {
        this.name = name;
        this.weight = weight;
        this.height = height / 100;
        this.bmi = weight / (this.height * this.height);
    }

    // Method to get BMI category
    String getStatus() {
        if (bmi < 18.5) {
            return "Underweight";
        }
        else if (bmi >= 18.5 && bmi < 25) {
            return "Normal";
        }
        else if (bmi >= 25 && bmi < 30) {
            return "Overweight";
        }
        else {
            return "Obese";
        }
    }

    // Display method
    void display() {
        System.out.println("Name: " + name + 
                           " | BMI: " + bmi + 
                           " | Status: " + getStatus());
    }
}

public class BMI_System {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LinkedList<Person> list = new LinkedList<>();
        Stack<Person> stack = new Stack<>();
        Queue<Person> queue = new LinkedList<>();
        HashMap<String, Double> map = new HashMap<>();

        System.out.println("===== BMI SYSTEM =====");

        System.out.print("Enter number of people: ");
        int n = sc.nextInt();
        sc.nextLine();

        for(int i=0;i<n;i++){

            System.out.print("Enter name: ");
            String name = sc.nextLine();

            System.out.print("Enter weight (kg): ");
            double weight = sc.nextDouble();

            System.out.print("Enter height (cm): ");
            double height = sc.nextDouble();
            sc.nextLine();

            Person p = new Person(name, weight, height);

            list.add(p);
            stack.push(p);
            queue.add(p);
            map.put(name, p.bmi);
        }

        // Linked List Display
        System.out.println("\n--- Linked List Data ---");
        for(Person p : list){
            p.display();
        }

        // Searching
        System.out.print("\nEnter name to search BMI: ");
        String searchName = sc.nextLine();

        boolean found = false;

        for(Person p : list){
            if(p.name.equalsIgnoreCase(searchName)){
                p.display();
                found = true;
                break;
            }
        }

        if(!found){
            System.out.println("Person not found");
        }

        // Sorting
        list.sort((a,b) -> Double.compare(a.bmi,b.bmi));

        System.out.println("\n--- Sorted BMI List ---");
        for(Person p : list){
            p.display();
        }

        // Stack
        System.out.println("\n--- Stack (Last BMI calculated) ---");
        if(!stack.isEmpty()){
            stack.peek().display();
        }

        // Queue
        System.out.println("\n--- Queue Processing ---");
        while(!queue.isEmpty()){
            Person p = queue.poll();
            p.display();
        }

        // HashMap
        System.out.println("\n--- HashMap Data ---");
        for(String key : map.keySet()){
            System.out.println(key + " -> BMI: " + map.get(key));
        }

        sc.close();
    }
}