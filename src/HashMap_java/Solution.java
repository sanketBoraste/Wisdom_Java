package HashMap_java;

import java.security.Key;
import java.util.*;

public class Solution {
    static HashMap<String,Integer> studentRec=new HashMap<>();

    public static void store(){
        studentRec.put("Sahil",100);
        studentRec.put("Swami",92);
    }

    public static void search(){
        int marks =studentRec.get("Sahil");
        System.out.println("the marks of is"+marks);
    }

    public static void update(){
        studentRec.replace("Sahil",52);
        System.out.println("the marks of is"+studentRec.get("Sahil"));
    }

    public static void remove(){
        studentRec.remove("Swami");
        if (!studentRec.containsKey("Swami"))
            System.out.println("Record deleted");
    }

    public static void show(){
        for (String key : studentRec.keySet()) {
            System.out.println(key+":"+studentRec.get(key));
        }
    }

    public static void highestMarks(){
        int marks = Integer.MIN_VALUE;
        String name = null;
        for (String key : studentRec.keySet()) {
            if (studentRec.get(key) > marks) {
                marks = studentRec.get(key);
                name = key;
            }
        }
        System.out.println("the marks of " + name +" is"+marks);
    }

    public static void lolwestMarks(){
        int marks = Integer.MAX_VALUE;
        String name = null;
        for (String key : studentRec.keySet()) {
            if (studentRec.get(key) < marks) {
                marks = studentRec.get(key);
                name = key;
            }
        }
        System.out.println("the marks of " + name +" is"+marks);
    }

    public static void frequency(){
        int array[] = {1,2,3,4,5,6,1,2,3,4};
        TreeSet<Integer> duplicate=new TreeSet<>();
        ArrayList<Integer> unique=new ArrayList<>();
        HashMap<Integer,Integer> map=new HashMap<>();
        for (int n : array) {
            if (map.containsKey(n)) {
                map.put(n,map.get(n)+1);
            }else{
                map.put(n,1);
            }
        }

        System.out.println("The Element with frequency of ");
        for (int n : map.keySet()) {
            if (map.get(n) == 1){
                unique.add(n);
            }else if (map.get(n) > 1){
                duplicate.add(n);
            }
            System.out.print(n+" : "+map.get(n)+"  ");
        }
        System.out.println(" ");
        System.out.println("The unique element are ");
        for (int n : unique) {
            System.out.print(n+" ");
        }
        System.out.println("The duplicate element are ");
        for (int n : duplicate) {
            System.out.print(n+" ");
        }

        int array1[] = {1,2,3,4,5,6,1,2,3,4};
        for (int n : array1) {
            if (map.containsKey(n)) {
                map.put(n,map.get(n)+1);
            }else{
                map.put(n,1);
            }
        }

        System.out.println("The Element with frequency of ");
        for (int n : map.keySet()) {
            if (map.get(n) == 1){
                unique.add(n);
            }else if (map.get(n) > 1){
                duplicate.add(n);
            }
            System.out.print(n+" is "+map.get(n)+" ");
        }
        HashMap<Integer, Integer> map1 = new HashMap<>();
        for (int n : array) {
            if (map1.containsKey(n)) {
                map1.put(n, map.get(n) + 1);
            } else {
                map1.put(n, 1);
            }
        }
        for (int n : array) {
            if (map1.get(n) == 1) {
                System.out.println("First Non-Repeating Element: " + n);
                return;
            }
        }
        System.out.println("No Non-Repeating Element Found");

        HashMap<Character, Integer> map2 = new HashMap<>();
        String str = "this is the end";
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (map2.containsKey(ch)) {
                map2.put(ch, map.get(ch) + 1);
            } else {
                map2.put(ch, 1);
            }
        }
        for (char ch : map2.keySet()) {
            System.out.println(ch + " : " + map.get(ch));
        }

    }

    public static void intermidiate() {
        int[] array = {1, 2, 3, 2, 4, 3, 2, 5, 3, 3};
        HashMap<Integer, Integer> frequency = new HashMap<>();
        for (int n : array) {
        if (frequency.containsKey(n)) {
            frequency.put(n, frequency.get(n) + 1);
        } else {
            frequency.put(n, 1);
        }
    }
    int first = 0, second = 0;
    int max1 = 0, max2 = 0;
        for (int n : array) {
        int count = frequency.get(n);
        if (count > max1) {
            max2 = max1;
            second = first;
            max1 = count;
            first = n;
        } else if (count > max2 && n != first) {
            max2 = count;
            second = n;
        }
    }

        System.out.println("First: " + first + " = " + max1);
        System.out.println("Second: " + second + " = " + max2);

        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {3, 4, 5, 6, 7};
        HashSet<Integer> set = new HashSet<>();
        for (int n : arr1) {
        set.add(n);
    }
        System.out.println("Common Elements:");
        for (int n : arr2) {
        if (set.contains(n)) {
            System.out.println(n);
            set.remove(n);
        }
    }

    int[] nums = {2, 7, 11, 15};
    int target = 9;

    HashSet<Integer> numbers = new HashSet<>();
    boolean pairFound = false;
        for (int n : nums) {
        int complement = target - n;
        if (numbers.contains(complement)) {
            System.out.println(complement + " + " + n + " = " + target);
            pairFound = true;
            break;
        }
        numbers.add(n);
    }

        if (!pairFound) {
        System.out.println("No Pair Found");
    }
        System.out.println("\n Student Marks Management");
        HashMap<String, Integer> students = new HashMap<>();
        students.put("Sahil", 85);
        students.put("Swami", 90);
        students.put("Rahul", 75);
        System.out.println("Sahil Marks: " + students.get("Sahil"));
        students.replace("Sahil", 95);
        students.remove("Rahul");
        for (String name : students.keySet()) {
            System.out.println(name + " : " + students.get(name));
        }

        System.out.println("\n Product Inventory");
        HashMap<String, Integer> products = new HashMap<>();
        products.put("Laptop", 10);
        products.put("Mouse", 25);
        products.put("Keyboard", 15);
        System.out.println("Laptop Stock: " + products.get("Laptop"));
        products.replace("Mouse", 30);
        products.remove("Keyboard");
        for (String product : products.keySet()) {
            System.out.println(product + " : " + products.get(product));
        }

        System.out.println("\n Employee Management");
        HashMap<Integer, String> employees = new HashMap<>();
        employees.put(101, "Sanket - Developer - Pune");
        employees.put(102, "Rahul - Tester - Mumbai");
        employees.put(103, "Amit - Manager - Nashik");

        System.out.println("Employee 101: " + employees.get(101));
        employees.replace(102, "Rahul - Senior Tester - Mumbai");
        employees.remove(103);
        for (int id : employees.keySet()) {
            System.out.println(id + " : " + employees.get(id));
        }
}

    public static void main(String[] args) {

        System.out.println("--- Store Records ---");
        store();
        show();

        System.out.println("--- Search Record ---");
        search();

        System.out.println("--- Update Record ---");
        update();
        show();

        System.out.println("--- Remove Record ---");
        remove();
        show();

        frequency();
        intermidiate();
    }
}