package org.example;

public   class Person {
    public int id;
    private String name;
    private String gender;
    public Person(){}
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
    public void eat(){
        System.out.println("吃");
    }


}
