package org.example.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import org.example.Annotation.DateRange;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@DateRange
public class TourDto {
    @Pattern(regexp = "^(VN_|INT_)\\d{5}$", message = "Mã Tour phải bắt đầu bằng VN_ hoặc INT_ kèm 5 chữ số")
    private String tourCode;

    @Min(value = 1, message = "Giá người lớn phải lớn hơn 0")
    private Long adultPrice;

    @Min(value = 0, message = "Giá trẻ em không được âm")
    private Long childPrice;

    @FutureOrPresent(message = "Ngày khởi hành không được ở quá khứ")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;

    public TourDto() {
    }

    public TourDto(String tourCode, Long adultPrice, Long childPrice, LocalDate startDate, LocalDate endDate) {
        this.tourCode = tourCode;
        this.adultPrice = adultPrice;
        this.childPrice = childPrice;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String getTourCode() {
        return tourCode;
    }

    public void setTourCode(String tourCode) {
        this.tourCode = tourCode;
    }

    public Long getAdultPrice() {
        return adultPrice;
    }

    public void setAdultPrice(Long adultPrice) {
        this.adultPrice = adultPrice;
    }

    public Long getChildPrice() {
        return childPrice;
    }

    public void setChildPrice(Long childPrice) {
        this.childPrice = childPrice;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}