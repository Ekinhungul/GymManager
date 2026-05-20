package com.gym.service;

import com.gym.model.Payment;
import com.gym.repository.PaymentRepository;

import java.sql.SQLException;
import java.util.List;

public class PaymentService {
    private PaymentRepository paymentRepository = new PaymentRepository();

    public void addPayment(int memberId, double amount, String paymentDate) {
        if (amount <= 0) {
            System.out.println("HATA: Odeme tutari 0'dan buyuk olmali!");
            return;
        }

        try {
            Payment payment = new Payment();
            payment.setMemberId(memberId);
            payment.setAmount(amount);
            payment.setPaymentDate(paymentDate);
            paymentRepository.save(payment);
            System.out.println("Odeme basariyla eklendi. Tutar: " + amount + " TL");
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
