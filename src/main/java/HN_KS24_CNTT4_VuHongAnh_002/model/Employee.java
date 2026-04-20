package HN_KS24_CNTT4_VuHongAnh_002.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class Employee {
    @NotBlank(message = "id không được chứa khoảng trắng")
    @NotNull(message = "id không được trống")
    private String id;
    @NotNull(message = "tên không được để trống")
    @Size(min = 5, max = 50, message = "Tên phải có độ dài từ 5 đến 50 kí tự")
    private String fullName;
    @NotNull(message = "Position không được để trống")
    private String position;
    @Size(min = 1, message = "Lương không được nhỏ hơn hoặc bằng không")
    private Double salary;
    private String avatar;

    public Employee(){

    }
    public Employee(String id, String fullName, String position, Double salary, String avatar) {
        this.id = id;
        this.fullName = fullName;
        this.position = position;
        this.salary = salary;
        this.avatar = avatar;
    }

    public String getId(String string) {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }
}
