package org.example;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class MyProductMap {
    private List<Producto>[] hashTable;
    private final int MAX_SIZE = 1001;
    private int size;

    public MyProductMap() {
        hashTable = new List[MAX_SIZE];
        size = 0;
    }

    private int hash(int key) {
        return key % hashTable.length;
    }

    public void put(int codigo, String nombre, double precio){
        Producto producto  = new Producto(codigo, nombre, precio);
        int hashedKey = hash(codigo);

        if(hashTable[hashedKey] == null){
            hashTable[hashedKey] = new LinkedList<Producto>();
        }

        for(Producto product : hashTable[hashedKey]){
            if(product.getCodigo() == codigo){
                product.setPrecio(precio);
                product.setNombre(nombre);
                return;

            }
        }
        hashTable[hashedKey].add(producto);

    }

    public String get(int codigo){
        int hashedKey = hash(codigo);

        if(hashTable[hashedKey] == null){
            return "No encontrado";
        }

        for(Producto product : hashTable[hashedKey]){
            if(product.getCodigo() == codigo){
                return product.toString();
            }
        }
        return "No encontrado";
    }

    public void remove(int codigo){
        int hashedKey = hash(codigo);

        if(hashTable[hashedKey] == null){
            return;
        }

        for(Producto product : hashTable[hashedKey]){
            if(product.getCodigo() == codigo){
                hashTable[hashedKey].remove(product);
                return;
            }
        }
    }

    public boolean containsKey(int codigo){
        int hashedKey = hash(codigo);

        if(hashTable[hashedKey] == null){
            return false;
        }

        for(Producto product : hashTable[hashedKey]){
            if(product.getCodigo() == codigo){
                return true;
            }
        }

        return false;
    }

    public void printAll(){
        for(List<Producto> list : hashTable){
            if(list != null){
                for(Producto product : list){
                    System.out.println(product);
                }
            }
        }

    }




}
