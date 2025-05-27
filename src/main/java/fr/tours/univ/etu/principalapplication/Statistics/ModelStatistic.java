package fr.tours.univ.etu.principalapplication.Statistics;

import java.util.HashMap;

public class ModelStatistic {

    private HashMap<String,Double> nameAndWork;

    public ModelStatistic() {
        nameAndWork = new HashMap<>();
    }

    public void add(String name, double work) {
        nameAndWork.put(name,work);
    }

    public HashMap<String,Double> getNameAndWork() {
        return nameAndWork;
    }
}
