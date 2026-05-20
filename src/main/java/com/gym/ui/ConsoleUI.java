package com.gym.ui;

import com.gym.model.Package;
import com.gym.model.Trainer;
import com.gym.model.Member;
import com.gym.model.MemberDetail;
import com.gym.model.Payment;
import com.gym.model.Specialty;
import com.gym.service.PackageService;
import com.gym.service.TrainerService;
import com.gym.service.MemberService;
import com.gym.service.PaymentService;
import com.gym.service.StatsService;

import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
    private Scanner scanner = new Scanner(System.in);
    private PackageService packageService = new PackageService();
    private TrainerService trainerService = new TrainerService();
    private MemberService memberService = new MemberService();
    private PaymentService paymentService = new PaymentService();
    private StatsService statsService = new StatsService();

    public void start() {
        while (true) {
            System.out.println("\n===== SPOR SALONU YONETIM SISTEMI =====");
            System.out.println("1. Paket Islemleri");
            System.out.println("2. Antrenor Islemleri");
            System.out.println("3. Uye Islemleri");
            System.out.println("4. Odeme Islemleri");
            System.out.println("5. Istatistikler");
            System.out.println("0. Cikis");
            System.out.print("Seciminiz: ");

            int secim = scanner.nextInt();
            scanner.nextLine();

            switch (secim) {
                case 1:
                    paketMenusu();
                    break;
                case 2:
                    antrenorMenusu();
                    break;
                case 3:
                    uyeMenusu();
                    break;
                case 4:
                    odemeMenusu();
                    break;
                case 5:
                    statsService.showStatistics();
                    break;
                case 0:
                    System.out.println("Cikis yapiliyor...");
                    return;
                default:
                    System.out.println("Gecersiz secim!");
            }
        }
    }

    private void paketMenusu() {
        System.out.println("\n--- PAKET ISLEMLERI ---");
        System.out.println("1. Paket Ekle");
        System.out.println("2. Paketleri Listele");
        System.out.println("3. Paket Sil");
        System.out.println("0. Geri");
        System.out.print("Seciminiz: ");

        int secim = scanner.nextInt();
        scanner.nextLine();

        switch (secim) {
            case 1:
                System.out.print("Paket adi: ");
                String name = scanner.nextLine();
                System.out.print("Sure (gun): ");
                int days = scanner.nextInt();
                System.out.print("Fiyat: ");
                double price = scanner.nextDouble();
                packageService.addPackage(name, days, price);
                break;
            case 2:
                List<Package> packages = packageService.getAllPackages();
                if (packages.isEmpty()) {
                    System.out.println("Hic paket bulunamadi.");
                } else {
                    for (Package p : packages) {
                        System.out.println(p);
                    }
                }
                break;
            case 3:
                System.out.print("Silinecek paket ID: ");
                int id = scanner.nextInt();
                packageService.deletePackage(id);
                break;
            case 0:
                break;
        }
    }

    private void antrenorMenusu() {
        System.out.println("\n--- ANTRENOR ISLEMLERI ---");
        System.out.println("1. Antrenor Ekle");
        System.out.println("2. Antrenorleri Listele");
        System.out.println("3. Antrenor Sil");
        System.out.println("0. Geri");
        System.out.print("Seciminiz: ");

        int secim = scanner.nextInt();
        scanner.nextLine();

        switch (secim) {
            case 1:
                System.out.print("Antrenor adi: ");
                String name = scanner.nextLine();
                System.out.print("Telefon: ");
                String phone = scanner.nextLine();
                System.out.println("Uzmanlik secin:");
                Specialty[] specialties = Specialty.values();
                for (int i = 0; i < specialties.length; i++) {
                    System.out.println((i + 1) + ". " + specialties[i].getDisplayName());
                }
                System.out.print("Seciminiz (1-" + specialties.length + "): ");
                int specialtySecim = scanner.nextInt();
                scanner.nextLine();
                if (specialtySecim < 1 || specialtySecim > specialties.length) {
                    System.out.println("Gecersiz secim!");
                    break;
                }
                String specialty = specialties[specialtySecim - 1].getDisplayName();
                trainerService.addTrainer(name, phone, specialty);
                break;
            case 2:
                List<Trainer> trainers = trainerService.getAllTrainers();
                if (trainers.isEmpty()) {
                    System.out.println("Hic antrenor bulunamadi.");
                } else {
                    for (Trainer t : trainers) {
                        System.out.println(t);
                    }
                }
                break;
            case 3:
                System.out.print("Silinecek antrenor ID: ");
                int id = scanner.nextInt();
                trainerService.deleteTrainer(id);
                break;
            case 0:
                break;
        }
    }

    private void uyeMenusu() {
        System.out.println("\n--- UYE ISLEMLERI ---");
        System.out.println("1. Uye Ekle");
        System.out.println("2. Uyeleri Listele");
        System.out.println("3. Uye Sil");
        System.out.println("4. Uye Ara (isimle)");
        System.out.println("5. Detayli Uye Listesi");
        System.out.println("6. Suresi Dolmus Uyeler");
        System.out.println("7. Uye Guncelle");
        System.out.println("0. Geri");
        System.out.print("Seciminiz: ");

        int secim = scanner.nextInt();
        scanner.nextLine();

        switch (secim) {
            case 1:
                System.out.println("\nMevcut paketler:");
                for (Package p : packageService.getAllPackages()) {
                    System.out.println("  ID:" + p.getId() + " - " + p.getName() + " (" + p.getPrice() + " TL)");
                }
                System.out.println("Mevcut antrenorler:");
                for (Trainer t : trainerService.getAllTrainers()) {
                    System.out.println("  ID:" + t.getId() + " - " + t.getName() + " (" + t.getSpecialty() + ")");
                }
                System.out.print("Uye adi: ");
                String name = scanner.nextLine();
                System.out.print("Telefon: ");
                String phone = scanner.nextLine();
                System.out.print("Paket ID: ");
                int packageId = scanner.nextInt();
                System.out.print("Antrenor ID: ");
                int trainerId = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Baslangic tarihi (gg/aa/yyyy): ");
                String startDate = scanner.nextLine();
                memberService.addMember(name, phone, packageId, trainerId, startDate);
                break;
            case 2:
                List<Member> members = memberService.getAllMembers();
                if (members.isEmpty()) {
                    System.out.println("Hic uye bulunamadi.");
                } else {
                    for (Member m : members) {
                        System.out.println(m);
                    }
                }
                break;
            case 3:
                System.out.print("Silinecek uye ID: ");
                int id = scanner.nextInt();
                memberService.deleteMember(id);
                break;
            case 4:
                System.out.print("Aranacak isim: ");
                String searchName = scanner.nextLine();
                List<Member> results = memberService.searchByName(searchName);
                if (results.isEmpty()) {
                    System.out.println("'" + searchName + "' ile eslesen uye bulunamadi.");
                } else {
                    System.out.println(results.size() + " uye bulundu:");
                    for (Member m : results) {
                        System.out.println(m);
                    }
                }
                break;
            case 5:
                List<MemberDetail> details = memberService.getAllMemberDetails();
                if (details.isEmpty()) {
                    System.out.println("Hic uye bulunamadi.");
                } else {
                    for (MemberDetail d : details) {
                        System.out.println(d);
                    }
                }
                break;
            case 6:
                memberService.showExpiredMembers();
                break;
            case 7:
                System.out.print("Guncellenecek uye ID: ");
                int updateId = scanner.nextInt();
                scanner.nextLine();
                System.out.println("\nMevcut paketler:");
                for (Package p : packageService.getAllPackages()) {
                    System.out.println("  ID:" + p.getId() + " - " + p.getName());
                }
                System.out.println("Mevcut antrenorler:");
                for (Trainer t : trainerService.getAllTrainers()) {
                    System.out.println("  ID:" + t.getId() + " - " + t.getName());
                }
                System.out.print("Yeni ad: ");
                String newName = scanner.nextLine();
                System.out.print("Yeni telefon: ");
                String newPhone = scanner.nextLine();
                System.out.print("Yeni paket ID: ");
                int newPackageId = scanner.nextInt();
                System.out.print("Yeni antrenor ID: ");
                int newTrainerId = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Yeni baslangic tarihi (gg/aa/yyyy): ");
                String newStartDate = scanner.nextLine();
                memberService.updateMember(updateId, newName, newPhone, newPackageId, newTrainerId, newStartDate);
                break;
            case 0:
                break;
        }
    }

    private void odemeMenusu() {
        System.out.println("\n--- ODEME ISLEMLERI ---");
        System.out.println("1. Odeme Ekle");
        System.out.println("2. Odemeleri Listele");
        System.out.println("3. Odeme Sil");
        System.out.println("0. Geri");
        System.out.print("Seciminiz: ");

        int secim = scanner.nextInt();
        scanner.nextLine();

        switch (secim) {
            case 1:
                System.out.println("\nMevcut uyeler:");
                for (Member m : memberService.getAllMembers()) {
                    System.out.println("  ID:" + m.getId() + " - " + m.getName());
                }
                System.out.print("Uye ID: ");
                int memberId = scanner.nextInt();
                System.out.print("Tutar (TL): ");
                double amount = scanner.nextDouble();
                scanner.nextLine();
                System.out.print("Odeme tarihi (gg/aa/yyyy): ");
                String paymentDate = scanner.nextLine();
                paymentService.addPayment(memberId, amount, paymentDate);
                break;
            case 2:
                List<Payment> payments = paymentService.getAllPayments();
                if (payments.isEmpty()) {
                    System.out.println("Hic odeme bulunamadi.");
                } else {
                    for (Payment p : payments) {
                        System.out.println(p);
                    }
                }
                break;
            case 3:
                System.out.print("Silinecek odeme ID: ");
                int id = scanner.nextInt();
                paymentService.deletePayment(id);
                break;
            case 0:
                break;
        }
    }
}
