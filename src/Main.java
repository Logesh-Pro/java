import java.util.HashMap;
public class Main {
    public static void main(String[] args){
        HashMap<String, Integer> empids = new HashMap<>();
        empids.put("Logesh",1);
        empids.put("Barathraj",2);
        empids.put("Rishon",3);
        System.out.println(empids);
        System.out.println(empids.get("Logesh"));
        System.out.println(empids.containsKey("Barathraj"));
        System.out.println(empids.containsKey("kevin"));
        System.out.println(empids.containsValue(6));
        System.out.println(empids.containsValue(3));
        empids.put("Rishon",4);
        System.out.println(empids);
        empids.replace("Logesh",22);
        System.out.println(empids);
        empids.replace("Karthick",23);
        System.out.println(empids);
        empids.putIfAbsent("Logesh",45);
        System.out.println(empids);
        empids.putIfAbsent("Karthick",45);
        System.out.println(empids);
        empids.remove("Karthick");
        System.out.println(empids);
    }
}