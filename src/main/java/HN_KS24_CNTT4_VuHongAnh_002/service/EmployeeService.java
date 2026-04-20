package HN_KS24_CNTT4_VuHongAnh_002.service;

import HN_KS24_CNTT4_VuHongAnh_002.model.Employee;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

@Service
@RequestMapping("/service")
public class EmployeeService {
    public void addEmployee(){
        System.out.println("Hãy nhập id cho nhân viên mới: ");

    }
}
