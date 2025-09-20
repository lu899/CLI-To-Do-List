public class Task {
    private int id;
    private String description;
    private boolean completed;

    public Task(int id, String description){
        this.id = id;
        this.description = description;
        completed = false;
    }

    public void setCompleted(){
        this.completed = true;
    }

    public void setUncompleted(){
        this.completed = false;
    }

    public String getDescripton(){
        return this.description;
    }

    public int getId(){
        return this.id;
    }

    public boolean getStatus(){
        return this.completed;
    }

    public String toString(){
        return completed ? id + ". " + description + " - done" : id + ". " + description + " - pending";
    }
}