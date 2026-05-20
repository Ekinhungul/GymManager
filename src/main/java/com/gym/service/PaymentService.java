package com.gym.service;

import com.gym.model.Member;
import com.gym.model.Payment;
import com.gym.repository.MemberRepository;
import com.gym.repository.PaymentRepository;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

public class PaymentService {
    private PaymentRepository paymentRepository = new PaymentRepository();
    private MemberRepository memberRepository = new MemberRepository();
    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public void addPayment(int memberId, double amount, String paymentDate) {
        if (amount <= 0) {
            System.out.println("HATA: Odeme tutari 0'dan buyuk olmali!");
            return;
        }
        try {
            LocalDate.parse(paymentDate, dateFormatter);
        } catch (DateTimeParseException e) {
            System.out.println("HATA: Tarih formati gg/aa/yyyy olmali!");
            return;
        }

        try {
            Member member = memberRepository.findById(memberId);
            if (member == null) {
                System.out.println("HATA: Uye bulunamadi! ID: " + memberId);
                return;
            }

            Payment payment = new Payment();
            payment.setMemberId(memberId);
            payment.setAmount(amount);
            payment.setPaymentDate(paymentDate);
            paymentRepository.save(payment);
            System.out.println("Odeme eklendi: " + member.getName() + " - " + amount + " TL");
        } catch (SQLException e) {
            System.out.println("HATA: Odeme eklenemedi - " + e.getMessage());
        }
    }

    public List<Payment> getAllPayments() {
        try {
            return paymentRepository.findAll();
        } catch (SQLException e) {
            System.out.println("HATA: Odemeler listelenemedi - " + e.getMessage());
            return List.of();
        }
    }

    public void deletePayment(int id) {
        try {
            paymentRepository.deleteById(id);
            System.out.println("Odeme silindi. ID: " + id);
        } catch (SQLException e) {
            System.out.println("HATA: Odeme silinemedi - " + e.getMessage());
        }
    }
}
