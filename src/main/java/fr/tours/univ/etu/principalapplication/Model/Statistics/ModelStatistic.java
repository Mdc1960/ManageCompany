package fr.tours.univ.etu.principalapplication.Model.Statistics;

import java.util.HashMap;

public class ModelStatistic {

    private HashMap<String,Long> nameAndWork;

    public ModelStatistic() {
        nameAndWork = new HashMap<>();
    }

    public void add(String name, long work) {
        nameAndWork.put(name,work);
    }

    public HashMap<String,Long> getNameAndWork() {
        return nameAndWork;
    }
}
