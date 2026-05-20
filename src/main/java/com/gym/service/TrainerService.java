package com.gym.service;

import com.gym.model.Specialty;
import com.gym.model.Trainer;
import com.gym.repository.CrudRepository;
import com.gym.repository.TrainerRepository;

import java.sql.SQLException;
import java.util.List;

public class TrainerService {
    private CrudRepository<Trainer> trainerRepository = new TrainerRepository();

    public void addTrainer(String name, String phone, String specialty) {
        if (name == null || name.isEmpty()) {
            System.out.println("HATA: Antrenor adi bos olamaz!");
            return;
        }
        if (!Specialty.isValid(specialty)) {
            System.out.println("HATA: Gecersiz uzmanlik! Secenekler: Fitness, Pilates, CrossFit");
            return;
        }

        try {
            Trainer trainer = new Trainer();
            trainer.setName(name);
            trainer.setPhone(phone);
            trainer.setSpecialty(specialty);
            trainerRepository.save(trainer);
            System.out.println("Antrenor basariyla eklendi: " + name);
        } catch (SQLException e) {
            System.out.println("HATA: Antrenor eklenemedi - " + e.getMessage());
        }
    }

    public List<Trainer> getAllTrainers() {
        try {
            return trainerRepository.findAll();
        } catch (SQLException e) {
            System.out.println("HATA: Antrenorler listelenemedi - " + e.getMessage());
            return List.of();
        }
    }

    public void deleteTrainer(int id) {
        try {
            trainerRepository.deleteById(id);
            System.out.println("Antrenor silindi. ID: " + id);
        } catch (SQLException e) {
            System.out.println("HATA: Antrenor silinemedi - " + e.getMessage());
        }
    }
}
