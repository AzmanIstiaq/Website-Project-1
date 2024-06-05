package app;

public class Personas {
    private String name;
    private String image;
    private String needs;
    private String goals;

    public Personas (String name, String image, String needs, String goals) {
        this.name = name;
        this.image= image;
        this.needs = needs;
        this.goals = goals;
    }

    public String getName() {
        return name;
    }

    public String getImage() {
        return image;
    }

    public String getNeeds() {
        return needs;
    }

    public String getGoals() {
        return goals;
    }
}


