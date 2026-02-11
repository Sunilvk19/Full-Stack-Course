package com.bufferzero;

import java.util.Arrays;

public class CustomPush{
    private int[] ar;
    private int size;

    public CustomPush() {
        ar = new int[2];
        size = 0;
    }
    public void increase(){
        int[] newArray = new int[(ar.length * 3 / 2) + 1];
        for(int i=0; i< ar.length; i++){
            newArray[i] = ar[i];
        }
        ar = newArray;
    }
    public void add(int value){
        if(size == ar.length){
            increase();
        }
        ar[size] = value;
        size++;
    }
    public void delete(int index){
        if(index < 0 || index >= size){
            throw new IndexOutOfBoundsException("Index is: "+index+"Size is: "+size);
        }
        for(int i = index; i<size-1; i++){
            ar[i] = ar[i+1];
        }
        ar[size - 1] = 0;
        size--;
    }
    public int[] toArray(){
        return Arrays.copyOf(ar,size);
    }

    @Override
    public String toString(){
        if(size == 0) return "[]";
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for(int i=0; i<size; i++){
            sb.append(ar[i]);
            if(i < size - 1){
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
