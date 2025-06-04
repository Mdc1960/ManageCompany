package fr.tours.univ.etu.principalapplication.Model.Statistics;

import java.util.HashMap;

/**
 * ModelStatistic class representing a model for barChart view.
 *
 * @author SUPER CODEURS
 * @version 1.0
 * */
public class ModelStatistic {

    /**
     * HashMap representing employee name and its wort times.
     * */
    private HashMap<String,Long> nameAndWork;

    public ModelStatistic() {
        nameAndWork = new HashMap<>();
    }

    /**
     * Add employee name and its works times.
     * @param name : String
     * @param work : int
     * */
    public void add(String name, long work) {
        nameAndWork.put(name,work);
    }

    public HashMap<String,Long> getNameAndWork() {
        return nameAndWork;
    }
}
