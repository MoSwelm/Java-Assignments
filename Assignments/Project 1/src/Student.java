public class Student {
    private int id;
    private String name;
    private double grade1,grade2,grade3;
    private double avgGrade;
//    public Student(int id, String name, double grade1, double grade2, double grade3) {
//        this.id = id;
//        this.name = name;
//        this.grade1 = grade1;
//        this.grade2 = grade2;
//        this.grade3 = grade3;
//    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getGrade1() {
        return grade1;
    }

    public void setGrade1(double grade1) {
        this.grade1 = grade1;
    }

    public double getGrade2() {
        return grade2;
    }

    public void setGrade2(double grade2) {
        this.grade2 = grade2;
    }

    public double getGrade3() {
        return grade3;
    }

    public void setGrade3(double grade3) {
        this.grade3 = grade3;
    }

    public void avgGrade() {
        this.avgGrade = getAvgGrade();
    }

    public double getAvgGrade() {
        return (this.grade1+this.grade2+this.grade3)/3;
    }


    public String isPassed() {
        avgGrade();
        if (this.avgGrade >= 50) return ("Student IDs: " + this.id + this.id +" and Name: "+this.name + " is Passed");
        else  return ("Student IDs: " + this.id +" and Name: "+this.name + " is not Passed");
    }
}



