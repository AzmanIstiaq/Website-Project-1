package app;

public class Personas {
    private String name;
    private byte[] image;
    private String needs;
    private String goals;

    public Personas (String name, byte[] image, String needs, String goals) {
        this.name = name;
        this.image= image;
        this.needs = needs;
        this.goals = goals;
    }

    public String getName() {
        return name;
    }

    public byte[] getImage() {
        return image;
    }

    public String getNeeds() {
        return needs;
    }

    public String getGoals() {
        return goals;
    }
}


