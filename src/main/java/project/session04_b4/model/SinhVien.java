package project.session04_b4.model;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@JacksonXmlRootElement(localName = "sinhvien")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class SinhVien {
    private String maSV;
    private String hoTen;
    private Double diemTB;
}
