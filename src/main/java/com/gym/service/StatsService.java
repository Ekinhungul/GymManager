package com.gym.service;

import com.gym.repository.MemberRepository;
import com.gym.repository.PaymentRepository;
import com.gym.repository.TrainerRepository;
import com.gym.repository.PackageRepository;

import java.sql.SQLException;

public class StatsService {
    private MemberRepository memberRepository = new MemberRepository();
    private PaymentRepository paymentRepository = new PaymentRepository();
    private TrainerRepository trainerRepository = new TrainerRepository();
    private PackageRepository packageRepository = new PackageRepository();

    public void showStatistics() {
        try {
            int memberCount = memberRepository.countMembers();
            int trainerCount = trainerRepository.findAll().size();
            int packageCount = packageRepository.findAll().size();
            int paymentCount = paymentRepository.findAll().size();
            double totalIncome = paymentRepository.getTotalIncome();

            System.out.println("\n===== ISTATISTIKLER =====");
            System.out.println("Toplam Uye Sayisi    : " + memberCount);
            System.out.println("Toplam Antrenor      : " + trainerCount);
            System.out.println("Toplam Paket         : " + packageCount);
            System.out.println("Toplam Odeme Sayisi  : " + paymentCount);
            System.out.println("Toplam Gelir (TL)    : " + totalIncome);
            System.out.println("========================");
        } catch (SQLException e) {
            System.out.println("HATA: Istatistikler alinamadi - " + e.getMessage());
        }
    }
}
