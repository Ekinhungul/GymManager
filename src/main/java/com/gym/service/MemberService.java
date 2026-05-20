package com.gym.service;

import com.gym.model.Member;
import com.gym.model.MemberDetail;
import com.gym.model.Package;
import com.gym.model.Trainer;
import com.gym.repository.MemberRepository;
import com.gym.repository.PackageRepository;
import com.gym.repository.TrainerRepository;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

public class MemberService {
    private MemberRepository memberRepository = new MemberRepository();
    private PackageRepository packageRepository = new PackageRepository();
    private TrainerRepository trainerRepository = new TrainerRepository();
    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public void addMember(String name, String phone, int packageId, int trainerId, String startDate) {
        if (name == null || name.isEmpty()) {
            System.out.println("HATA: Uye adi bos olamaz!");
            return;
        }
        if (!isValidDate(startDate)) {
            System.out.println("HATA: Tarih formati gg/aa/yyyy olmali! Ornek: 20/05/2026");
            return;
        }

        try {
            Package pkg = packageRepository.findById(packageId);
            if (pkg == null) {
                System.out.println("HATA: Paket bulunamadi! ID: " + packageId);
                return;
            }
            Trainer trainer = trainerRepository.findById(trainerId);
            if (trainer == null) {
                System.out.println("HATA: Antrenor bulunamadi! ID: " + trainerId);
                return;
            }

            Member member = new Member();
            member.setName(name);
            member.setPhone(phone);
            member.setPackageId(packageId);
            member.setTrainerId(trainerId);
            member.setStartDate(startDate);
            memberRepository.save(member);
            System.out.println("Uye basariyla eklendi: " + name);
            System.out.println("  Paket: " + pkg.getName() + " | Antrenor: " + trainer.getName());
        } catch (SQLException e) {
            System.out.println("HATA: Uye eklenemedi - " + e.getMessage());
        }
    }

    public void updateMember(int id, String name, String phone, int packageId, int trainerId, String startDate) {
        if (name == null || name.isEmpty()) {
            System.out.println("HATA: Uye adi bos olamaz!");
            return;
        }
        if (!isValidDate(startDate)) {
            System.out.println("HATA: Tarih formati gg/aa/yyyy olmali!");
            return;
        }

        try {
            Member existing = memberRepository.findById(id);
            if (existing == null) {
                System.out.println("HATA: Uye bulunamadi! ID: " + id);
                return;
            }
            if (packageRepository.findById(packageId) == null) {
                System.out.println("HATA: Paket bulunamadi! ID: " + packageId);
                return;
            }
            if (trainerRepository.findById(trainerId) == null) {
                System.out.println("HATA: Antrenor bulunamadi! ID: " + trainerId);
                return;
            }

            existing.setName(name);
            existing.setPhone(phone);
            existing.setPackageId(packageId);
            existing.setTrainerId(trainerId);
            existing.setStartDate(startDate);
            memberRepository.update(existing);
            System.out.println("Uye guncellendi: " + name);
        } catch (SQLException e) {
            System.out.println("HATA: Uye guncellenemedi - " + e.getMessage());
        }
    }

    private boolean isValidDate(String date) {
        try {
            LocalDate.parse(date, dateFormatter);
            return true;
        } catch (DateTimeParseException e) {
            return false;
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
        LocalDate today = LocalDate.now();
        boolean found = false;

        try {
            for (MemberDetail m : memberRepository.findAllWithDetails()) {
                try {
                    LocalDate start = LocalDate.parse(m.getStartDate(), dateFormatter);
                    LocalDate end = start.plusDays(m.getDurationDays());
                    if (end.isBefore(today)) {
                        System.out.println(m.getName() + " | Paket: " + m.getPackageName()
                                + " | Bitis: " + end.format(dateFormatter) + " (DOLDU)");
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
            if (memberRepository.findById(id) == null) {
                System.out.println("HATA: Uye bulunamadi! ID: " + id);
                return;
            }
            memberRepository.deleteById(id);
            System.out.println("Uye silindi. ID: " + id);
        } catch (SQLException e) {
            System.out.println("HATA: Uye silinemedi - " + e.getMessage());
        }
    }
}
