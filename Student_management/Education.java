package Student_management;
 //package inheritance;
// public class Education {
//     private String course;
//     private String university;
//     private int yop;
//     private double cgpa;

//     public Education(String course, String university, int yop, double cgpa){
//         super();
//         this.course = course;
//         this.university = university;
//         this.yop = yop;
//         this.cgpa = cgpa;


//     }
//     @Override
//     public String toString(){
//         return "Education [course=" + course + ", university=" + 
//         university + ", yop" + yop + ", cgpa=" + cgpa + "]";
//     }

    
// }
//--------------------------


public class Education {
    private String course;
    private String university;
    private int yop;
    private double cgpa;

    public Education(String course, String university, int yop, double cgpa) {
        super();
        this.course = course;
        this.university = university;
        this.yop = yop;
        this.cgpa = cgpa;
    }

    @Override
    public String toString() {
        return "Education [course=" + course + ", university=" + university +
               ", yop=" + yop + ", cgpa=" + cgpa + "]";
    }

    public int getYop() {
        return yop;
    }

    public String getCourse() {
        return course;
        
    }
}
