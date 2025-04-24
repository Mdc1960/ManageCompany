package fr.tours.univ.etu.principalapplication.DataCenter.DataInterface;

import java.util.ArrayList;

public interface DataInterface {

    <T> void write(T data, String path);
    <T> ArrayList<T> read(String path);
}
