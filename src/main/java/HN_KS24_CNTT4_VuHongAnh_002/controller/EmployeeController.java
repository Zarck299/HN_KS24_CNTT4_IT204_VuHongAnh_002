package HN_KS24_CNTT4_VuHongAnh_002.controller;

import HN_KS24_CNTT4_VuHongAnh_002.model.Employee;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/home")
public class EmployeeController {
    List<Employee> employee = new ArrayList<>();

    public EmployeeController() {
        Employee e1 = new Employee();
        e1.setId("1");
        e1.setFullName("Nguyễn Văn A");
        e1.setPosition("Fresher");
        e1.setSalary(1000000.0);
        e1.setAvatar("Hiển thị hình ảnh");

        Employee e2 = new Employee();
        e2.setId("2");
        e2.setFullName("Trần Thị B");
        e2.setPosition("Tester");
        e2.setSalary(2000000.0);
        e2.setAvatar("Hiển thị hình ảnh");

        Employee e3 = new Employee();
        e3.setId("3");
        e3.setFullName("Trần Minh C");
        e3.setPosition("FullStack");
        e3.setSalary(3000000.0);
        e3.setAvatar("Hiển thị hình ảnh");
    }

    @GetMapping
    public String listEmployee(Model model) {
        model.addAttribute("employees", employee);
        return "list-employee";
    }

    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("employees", listEmployee(model));
        return "employee-form";
    }

    @PostMapping()
    public String saveEmployee(@Valid @ModelAttribute("employee") Employee employee,
                               BindingResult result,
                               Model model) {
        if (result.hasErrors()) {
            model.addAttribute("employee", listEmployee(model));
            return "employee-form";
        }
        return "redirect:/employee";
    }
}
