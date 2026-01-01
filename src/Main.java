public class Main {
    public static void main(String[] args) {
        Calculator add = (a,b) -> a + b;
        Calculator multiply = (a,b) -> a * b;

        System.out.println(add.operate(5, 7));
        System.out.println(multiply.operate(12, 15));
    }

    static void findDayType(Day day){
       switch (day){
           case SATURDAY, SUNDAY -> System.out.println("Weekend");
           default-> System.out.println("Weekdays");
       }
    }

    static void showTrafficLight(TrafficLight trafficLight){
        switch (trafficLight){
            case RED -> System.out.println("Red");
            case YELLOW -> System.out.println("Yellow");
            case GREEN -> System.out.println("Green");
        }
    }
}
