package in.ramesh.ExceptionHandling.dto;
import jakarta.validation.constraints.*;

public class StudentRequestDTO {
    @NotBlank(message = "name should Not be Null/Empty/Blank")
    @Size(min = 3, max = 20 , message = "name should be within 3 to 20 letters only")
    private String name;

    @NotBlank(message = "email cannot Blank")
    @Email(message = "email should be in proper formate abc123@gmail.com")
    private String email;

    @NotBlank(message = "address is Required")
    private String address;

    @NotNull
    @Positive(message = "roll no should be +ve values")
    private long roll_no;

    @NotBlank(message = "Courses is Required")
    private String course;

    @NotNull(message = "Mobile no is Required")
    @Positive(message = "Mobile no should be +ve")
    @Min(value = 10,message = "mobile no should having be minimum 10 digits")
    private long mobile;

    /*
        here we use only fields same as Student2 Entity but only that a clients can send as a request.
        like ID field we don't allow client to send so here no need of id field

        and also apply validations on that fields when a client send a request then first verify that fields,
        any violation occurred then that particular message shows to client and
        this message showing we will do that in next application as Exception handling.
        and now if violation happened then it shows generic massage "400 bad request"
    */

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public long getRoll_no() {
        return roll_no;
    }

    public void setRoll_no(long roll_no) {
        this.roll_no = roll_no;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public long getMobile() {
        return mobile;
    }

    public void setMobile(long mobile) {
        this.mobile = mobile;
    }
}