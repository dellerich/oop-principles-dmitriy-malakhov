package com.company.university;

public class Aspirant extends Student {
    private String scientificWork;

    public Aspirant() {}

    public Aspirant(String firstName, String lastName, String group, double averageMark,String scientificWork) {
        super(firstName, lastName, group, averageMark);
        this.scientificWork = scientificWork;
    }

    public String getScientificWork() {
        return this.scientificWork;
    }

    public void setScientificWork(String scientificWork) {
        this.scientificWork = scientificWork;
    }

    @Override
    public int getScholarship() {
        if (this.getAverageMark() == 5){
            return 7000;
        } else
            return 4500;
    }
}
