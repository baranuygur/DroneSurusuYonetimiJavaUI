package com.mycompany.droneyonetimsistemi;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainFrame extends JFrame {

    private JList<String> droneList;
    private DefaultListModel<String> listModel;

    public MainFrame() {
        setTitle("Drone Sürüsü Yönetim Sistemi - Ana Kontrol Merkezi");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(44, 62, 80));
        JLabel titleLabel = new JLabel("Aktif Takım ID: 0074");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        topPanel.add(titleLabel);
        add(topPanel, BorderLayout.NORTH);

        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setBorder(BorderFactory.createTitledBorder("Bağlı Dronelar"));
        
        listModel = new DefaultListModel<>();
        listModel.addElement("Alpagu - (İstihbarat)");
        listModel.addElement("Seyit - (Lojistik)");
        listModel.addElement("Pars - (Kamikaze)");
        listModel.addElement("Temren - (Yakın Hava Desteği)");
        listModel.addElement("Mergen - (Sinyal Kesici)");

        droneList = new JList<>(listModel);
        droneList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(droneList);
        leftPanel.add(scrollPane, BorderLayout.CENTER);

        JButton btnDetail = new JButton("Seçili Drone Detayları");
        leftPanel.add(btnDetail, BorderLayout.SOUTH);
        add(leftPanel, BorderLayout.WEST);

        JPanel centerPanel = new JPanel();
        centerPanel.setBorder(BorderFactory.createTitledBorder("Radar Görünümü"));
        centerPanel.setLayout(new BorderLayout()); 
        
        RadarPanel radarPanel = new RadarPanel();
        centerPanel.add(radarPanel, BorderLayout.CENTER);
        
        add(centerPanel, BorderLayout.CENTER);

        // Listeden bir eleman seçildiğinde radarın anında güncellenmesini (yeşil olması için) sağlar
        droneList.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    radarPanel.repaint();
                }
            }
        });

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnAllReturn = new JButton("Tüm Sürüyü Geri Çağır");
        JButton btnEmergency = new JButton("Acil Durum İnişi");
        btnEmergency.setBackground(Color.RED);
        btnEmergency.setForeground(Color.WHITE);

        bottomPanel.add(btnAllReturn);
        bottomPanel.add(btnEmergency);
        add(bottomPanel, BorderLayout.SOUTH);

        btnDetail.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedDrone = droneList.getSelectedValue();
                if (selectedDrone != null) {
                    DroneDetailFrame detailFrame = new DroneDetailFrame(selectedDrone);
                    detailFrame.setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(MainFrame.this, 
                            "Lütfen listeden bir drone seçiniz!", 
                            "Uyarı", JOptionPane.WARNING_MESSAGE);
                }
            }
        });

        btnAllReturn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(MainFrame.this, 
                        "Tüm dronelara üsse dönme komutu gönderildi.", 
                        "Sürü Komutu", JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new MainFrame().setVisible(true);
            }
        });
    }

    class RadarPanel extends JPanel {
        private boolean showDots = true;

        public RadarPanel() {
            setBackground(Color.BLACK); 
            
            Timer blinkTimer = new Timer(500, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    showDots = !showDots; 
                    repaint(); 
                }
            });
            blinkTimer.start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int width = getWidth();
            int height = getHeight();
            int centerX = width / 2;
            int centerY = height / 2;
            int radius = Math.min(width, height) / 2 - 20;

            g2d.setColor(new Color(0, 150, 0)); 
            g2d.drawOval(centerX - radius, centerY - radius, radius * 2, radius * 2);
            g2d.drawOval(centerX - radius * 2 / 3, centerY - radius * 2 / 3, radius * 4 / 3, radius * 4 / 3);
            g2d.drawOval(centerX - radius / 3, centerY - radius / 3, radius * 2 / 3, radius * 2 / 3);

            g2d.drawLine(centerX, centerY - radius, centerX, centerY + radius);
            g2d.drawLine(centerX - radius, centerY, centerX + radius, centerY);

            // showDots kontrolünü artık içeride (drawDrone metodunda) yapıyoruz.
            drawDrone(g2d, centerX - 60, centerY - 50, "Alpagu");
            drawDrone(g2d, centerX + 100, centerY - 30, "Seyit");
            drawDrone(g2d, centerX - 50, centerY + 90, "Pars");
            drawDrone(g2d, centerX + 60, centerY + 70, "Temren");
            drawDrone(g2d, centerX + 15, centerY - 100, "Mergen");
        }

        private void drawDrone(Graphics2D g2d, int x, int y, String name) {
            // Sadece nokta yanıp söner
            if (showDots) {
                String selectedDrone = droneList.getSelectedValue();
                // Eğer sol taraftaki listeden seçilen drone, bu noktaya ait drone ise rengi YEŞİL yap
                if (selectedDrone != null && selectedDrone.startsWith(name)) {
                    g2d.setColor(Color.GREEN);
                } else {
                    g2d.setColor(Color.RED);
                }
                g2d.fillOval(x - 5, y - 5, 10, 10); 
            }
            
            // Drone isimleri HER ZAMAN görünür kalır (yanıp sönmez)
            g2d.setColor(Color.WHITE); 
            g2d.setFont(new Font("Arial", Font.BOLD, 11));
            g2d.drawString(name, x + 8, y + 4); 
        }
    }
}