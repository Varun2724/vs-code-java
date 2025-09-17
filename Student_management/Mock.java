package Student_management;

public class Mock {
    private String subject;
    private String trainer;
    private String date;
    private String rating;
    private String batchCode;

    public Mock(String subject, String trainer, String date, String rating, String batchCode){
        super();
        this.subject = subject;
        this.trainer = trainer;
        this.date = date;
        this.rating = rating;
        this.batchCode = batchCode;

    }
    @Override
    public String toString() {
        return "Mock [subject=" + subject + ",trainer=" + trainer +
         ",date=" + date + ",rating=" + rating + ",batchCode=" + batchCode + "]";
    }
    
}
