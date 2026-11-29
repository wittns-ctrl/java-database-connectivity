package ac.rca.oop.collections;

import java.util.HashMap;
import java.util.Map;

public class PhoneDirectory {
    public static void main(String[] args){
        HashMap<String, String> contacts = new HashMap<String, String> ();
        contacts.put("PM" , "+250788886794");
        contacts.put("Damascene10", "+25078884446777");
        contacts.put("Badman" , "+2507584875345");
        contacts.put("Eyochat" , "+250712345876");
        System.out.println("The principal's phone is "+contacts.get("PM"));
        System.out.println("Looping in a map");
        for(String s:contacts.keySet()){
            System.out.println(contacts.get(s));
        }
    }
}
