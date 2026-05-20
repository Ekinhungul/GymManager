package com.gym.service;

import com.gym.model.Package;
import com.gym.repository.CrudRepository;
import com.gym.repository.PackageRepository;

import java.sql.SQLException;
import java.util.List;

public class PackageService {
    private CrudRepository<Package> packageRepository = new PackageRepository();

    public void addPackage(String name, int durationDays, double price) {
        if (name == null || name.isEmpty()) {
            System.out.println("HATA: Paket adi bos olamaz!");
            return;
        }
        if (price <= 0) {
            System.out.println("HATA: Fiyat 0'dan buyuk olmali!");
            return;
        }
        
        try {
            Package pkg = new Package();
            pkg.setName(name);
            pkg.setDurationDays(durationDays);
            pkg.setPrice(price);
            packageRepository.save(pkg);
            System.out.println("Paket basariyla eklendi: " + name);
        } catch (SQLException e) {
            System.out.println("HATA: Paket eklenemedi - " + e.getMessage());
        }
    }

    public List<Package> getAllPackages() {
        try {
            return packageRepository.findAll();
        } catch (SQLException e) {
            System.out.println("HATA: Paketler listelenemedi - " + e.getMessage());
            return List.of();
        }
    }

    public void deletePackage(int id) {
        try {
            packageRepository.deleteById(id);
            System.out.println("Paket silindi. ID: " + id);
        } catch (SQLException e) {
            System.out.println("HATA: Paket silinemedi - " + e.getMessage());
        }
    }
}
