package app;

import java.util.ArrayList;

public class Personas {
    private String name;
    private String image;
    private ArrayList<String> needs;
    private ArrayList<String> goals;

    public Personas (String name, String image) {
        this.name = name;
        this.image= image;
        this.needs = new ArrayList<String>();
        this.goals = new ArrayList<String>();
    }

    public String getName() {
        return name;
    }

    public String getImage() {
        return image;
    }

    public ArrayList<String> getNeeds() {
        return needs;
    }

    public ArrayList<String> getGoals() {
        return goals;
    }

    public void addGoal (String goal) {
        goals.add(goal);
    }

    public void addNeed (String need) {
        needs.add(need);
    }
}


