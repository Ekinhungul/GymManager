package com.gym.service;

import com.gym.model.Member;
import com.gym.model.MemberDetail;
import com.gym.repository.MemberRepository;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

public class MemberService {
    private MemberRepository memberRepository = new MemberRepository();

    public void addMember(String name, String phone, int packageId, int trainerId, String startDate) {
        if (name == null || name.isEmpty()) {
            System.out.println("HATA: Uye adi bos olamaz!");
            return;
        }

        try {
            Member member = new Member();
            member.setName(name);
            member.setPhone(phone);
            member.setPackageId(packageId);
            member.setTrainerId(trainerId);
            member.setStartDate(startDate);
            memberRepository.save(member);
            System.out.println("Uye basariyla eklendi: " + name);
        } catch (SQLException e) {
            System.out.println("HATA: Uye eklenemedi - " + e.getMessage());
        }
    }

    public List<Member> getAllMembers() {
        try {
            return memberRepository.findAll();
        } catch (SQLException e) {
            System.out.println("HATA: Uyeler listelenemedi - " + e.getMessage());
            return List.of();
        }
    }

    public List<Member> searchByName(String name) {
        try {
            return memberRepository.findByName(name);
        } catch (SQLException e) {
            System.out.println("HATA: Arama yapilamadi - " + e.getMessage());
            return List.of();
        }
    }

    public List<MemberDetail> getAllMemberDetails() {
        try {
            return memberRepository.findAllWithDetails();
        } catch (SQLException e) {
            System.out.println("HATA: Uye detaylari listelenemedi - " + e.getMessage());
            return List.of();
        }
    }

    public void showExpiredMembers() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate today = LocalDate.now();
        boolean found = false;

        try {
            for (MemberDetail m : memberRepository.findAllWithDetails()) {
                try {
                    LocalDate start = LocalDate.parse(m.getStartDate(), formatter);
                    LocalDate end = start.plusDays(m.getDurationDays());
                    if (end.isBefore(today)) {
                        System.out.println(m.getName() + " | Paket: " + m.getPackageName()
                                + " | Bitis: " + end.format(formatter) + " (DOLDU)");
                        found = true;
                    }
                } catch (DateTimeParseException e) {
                    System.out.println("HATA: " + m.getName() + " icin gecersiz tarih: " + m.getStartDate());
                }
            }
            if (!found) {
                System.out.println("Suresi dolmus uye yok.");
            }
        } catch (SQLException e) {
            System.out.println("HATA: Uyeler kontrol edilemedi - " + e.getMessage());
        }
    }

    public void deleteMember(int id) {
        try {
            memberRepository.deleteById(id);
            System.out.println("Uye silindi. ID: " + id);
        } catch (SQLException e) {
            System.out.println("HATA: Uye silinemedi - " + e.getMessage());
        }
    }
}

