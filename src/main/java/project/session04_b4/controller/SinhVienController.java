package project.session04_b4.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import project.session04_b4.model.SinhVien;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping
public class SinhVienController {
    private static List<SinhVien> dssv = new ArrayList<>();
    static {
        dssv.add(new SinhVien("SV001", "Nguyen Van A", 7.5));
        dssv.add(new SinhVien("SV002", "Tran Thi B", 8.0));
        dssv.add(new SinhVien("SV003", "Le Van C", 6.5));
    }
    @GetMapping(value = "/sinhvien", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public List<SinhVien> getAllSinhVien() {
        return dssv;
    }
}
