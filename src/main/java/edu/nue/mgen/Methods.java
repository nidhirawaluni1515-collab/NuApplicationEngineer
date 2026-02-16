package edu.nue.mgen;

public class Methods {
    static void myMethod(String[] names){
        for(int i = 0; i < names.length / 2; i++){
            String temp = names[i];
            names[i] = names[names.length - 1 - i];
            names[names.length - 1 - i] = temp;
        }
        
        for(int i = 0; i < names.length; i++){
            String reversed = "";
            for(int j = names[i].length() - 1; j >= 0; j--){
                reversed = reversed + names[i].charAt(j);
            }
            names[i] = reversed;
        }
        
        for(String name : names){
            System.out.println(name);
        }
    }
    
    public static void main(String[] args){
        String[] names = {"Anne", "John", "Alex", "Jessica"};
        myMethod(names);
    }
}
