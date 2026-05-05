package org.example;


public class Main {
    public static void main(String[] args) {
        MyProductMap productMap = new MyProductMap();

        productMap.put(1,"manzana",3.5);
        productMap.put(202,"pan",5);
        productMap.put(303,"banano",1);
        productMap.put(420,"mandarina",6);
        productMap.put(500,"crema",7);
        productMap.put(6,"frijol",10);
        productMap.put(17,"arroz",13);

        productMap.put(1500,"queso",8.5);
        productMap.put(2303,"azucar",9.3);
        productMap.put(1006,"sal",11);


        System.out.println("Busquedas ");
        System.out.println(productMap.get(1));
        System.out.println(productMap.get(3));
        System.out.println(productMap.get(6));
        System.out.println(productMap.get(1006));
        System.out.println(productMap.get(5));
        System.out.println(productMap.containsKey(1006));
        System.out.println(productMap.containsKey(7));

        System.out.println("");
        System.out.println("Productos antes de eliminacion: ");
        productMap.printAll();

        productMap.remove(1);
        productMap.remove(303);

        System.out.println("");
        System.out.println("Productos despues de eliminacion: ");
        productMap.printAll();

    }
}
