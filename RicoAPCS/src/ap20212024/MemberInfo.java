package ap20212024;

public class MemberInfo {
    private String name; 
    private int gradYear;
    private boolean hasGoodStanding;
    
    public MemberInfo(String name, int year, boolean hasGoodStanding) {
        this.name = name;
        this.gradYear = year;
        this.hasGoodStanding = hasGoodStanding;
    }
    
    public int getGradYear() {
        return this.gradYear;
    }
    
    public boolean inGoodStanding() {
        return this.hasGoodStanding;
    }
    
    public String getName() {
        return this.name;
    }

  
    public void setName(String name) {
        this.name = name;
    }

    public void setGradYear(int gradYear) {
        this.gradYear = gradYear;
    }

    public void setHasGoodStanding(boolean hasGoodStanding) {
        this.hasGoodStanding = hasGoodStanding;
    }
}