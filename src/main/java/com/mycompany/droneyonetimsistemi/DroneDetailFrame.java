/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.droneyonetimsistemi;

/**
 *
 * @author baran
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DroneDetailFrame extends JFrame {

    public DroneDetailFrame(String droneName) {
        setTitle("Drone Detay Paneli - " + droneName);
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Sadece bu pencereyi kapat
        setLocationRelativeTo(null); // Ekranın ortasında aç
        setLayout(new BorderLayout(10, 10));

        // Başlık
        JLabel headerLabel = new JLabel(droneName + " Durum Ekranı", SwingConstants.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 18));
        headerLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(headerLabel, BorderLayout.NORTH);

        // Orta Panel: Bilgiler (GridLayout kullanarak alt alta dizeceğiz)
        JPanel infoPanel = new JPanel(new GridLayout(6, 2, 5, 10));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        infoPanel.add(new JLabel("Batarya Durumu:"));
        JProgressBar batteryBar = new JProgressBar(0, 100);
        batteryBar.setValue(78); // Temsili değer
        batteryBar.setStringPainted(true);
        batteryBar.setForeground(Color.GREEN);
        infoPanel.add(batteryBar);

        infoPanel.add(new JLabel("Bağlantı Kalitesi:"));
        infoPanel.add(new JLabel("%95 (Mükemmel)"));

        infoPanel.add(new JLabel("Yükseklik:"));
        infoPanel.add(new JLabel("120 Metre"));

        infoPanel.add(new JLabel("Hız:"));
        infoPanel.add(new JLabel("25 km/s"));

        infoPanel.add(new JLabel("Görev Durumu:"));
        infoPanel.add(new JLabel("Devriye Alanı B"));

        add(infoPanel, BorderLayout.CENTER);

        // Alt Panel: Kontrol Butonları
        JPanel controlPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        controlPanel.setBorder(BorderFactory.createTitledBorder("Manuel Kontrol"));

        JButton btnTakeoff = new JButton("Kalkış");
        JButton btnLand = new JButton("İniş");
        JButton btnReturn = new JButton("Eve Dön");
        JButton btnCamera = new JButton("Kamera Aç");

        controlPanel.add(btnTakeoff);
        controlPanel.add(btnLand);
        controlPanel.add(btnReturn);
        controlPanel.add(btnCamera);

        add(controlPanel, BorderLayout.SOUTH);

        // --- Olay (Event) Tanımlamaları ---
        // Sadece arayüz ödevi olduğu için butonlara basit mesajlar ekliyoruz
        
        btnReturn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(DroneDetailFrame.this, 
                        droneName + " için Eve Dönüş (RTH) protokolü başlatıldı.", 
                        "Komut Gönderildi", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        
        btnCamera.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(DroneDetailFrame.this, 
                        droneName + " kamera beslemesi bağlanıyor...", 
                        "Kamera", JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }
}
