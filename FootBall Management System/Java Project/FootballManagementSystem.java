import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class FootballManagementSystem {
    public static void main(String[] args) {
        WelcomePage wp = new WelcomePage();
        wp.jf.setVisible(true);
    }
}

class WelcomePage {
    JFrame jf;
    JPanel jp;
    JLabel welcomeLabel;
    JButton nextBtn;

    WelcomePage() {
        jf = new JFrame("Welcome to Fahim's Football Club");
        jf.setSize(800, 500);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //jp = new JPanel();   //if you don't want to use background image 
        //jp.setLayout(null);
		
		jp = new BackgroundPanel("bg.jpg"); // Custom background panel
        jp.setLayout(null); // Custom background panel

        welcomeLabel = new JLabel("Welcome to Fahim's Football Club");
        welcomeLabel.setBounds(250, 150, 300, 50);
        jp.add(welcomeLabel);

        nextBtn = new JButton("Next");
        nextBtn.setBounds(350, 250, 80, 40);
        nextBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                MenuPage mp = new MenuPage();
                jf.setVisible(false);
                mp.jf.setVisible(true);
            }
        });
        jp.add(nextBtn);

        jf.add(jp);
    }
}



class MenuPage {
    JFrame jf;
    JPanel jp;
    JButton addPlayerBtn;
    JButton removePlayerBtn;
    JButton viewPlayersBtn;

    MenuPage() {
        jf = new JFrame("Menu Page");
        jf.setSize(800, 500);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        jp = new BackgroundPanel("bg.jpg"); // Custom background panel
        jp.setLayout(null);

        addPlayerBtn = new JButton("Add Player");
        addPlayerBtn.setBounds(300, 150, 200, 50);
        addPlayerBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                AddPlayerPage app = new AddPlayerPage();
                jf.setVisible(false);
                app.jf.setVisible(true);
            }
        });
        jp.add(addPlayerBtn);
        
        removePlayerBtn = new JButton("Remove Player");
        removePlayerBtn.setBounds(300, 250, 200, 50);
        removePlayerBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                RemovePlayerPage app = new RemovePlayerPage();
                jf.setVisible(false);
                app.jf.setVisible(true);
            }
        });
        jp.add(removePlayerBtn);

        viewPlayersBtn = new JButton("View Players");
        viewPlayersBtn.setBounds(300, 350, 200, 50);
        viewPlayersBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                ViewPlayersPage vpp = new ViewPlayersPage();
                jf.setVisible(false);
                vpp.jf.setVisible(true);
            }
        });
        jp.add(viewPlayersBtn);

        jf.add(jp);
    }
}

class AddPlayerPage {
    JFrame jf;
    JPanel jp;
    JLabel playerNameLabel;
    JTextField playerNameTextField;
    JLabel playerJerseyLabel;
    JTextField playerJerseyTextField;
    JLabel playerPriceLabel;
    JTextField playerPriceTextField;
    JButton submitBtn;
    JButton backBtn;

    AddPlayerPage() {
        jf = new JFrame("Add Player Page");
        jf.setSize(800, 500);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		jp = new BackgroundPanel("bg.jpg"); // Custom background panel
        jp.setLayout(null);

        playerNameLabel = new JLabel("Player Name:");
        playerNameLabel.setBounds(50, 50, 100, 50);
        jp.add(playerNameLabel);

        playerNameTextField = new JTextField();
        playerNameTextField.setBounds(150, 50, 200, 50);
        jp.add(playerNameTextField);

        playerJerseyLabel = new JLabel("Jersey Number:");
        playerJerseyLabel.setBounds(50, 120, 100, 50);
        jp.add(playerJerseyLabel);

        playerJerseyTextField = new JTextField();
        playerJerseyTextField.setBounds(150, 120, 200, 50);
        jp.add(playerJerseyTextField);

        playerPriceLabel = new JLabel("Price:");
        playerPriceLabel.setBounds(50, 190, 100, 50);
        jp.add(playerPriceLabel);

        playerPriceTextField = new JTextField();
        playerPriceTextField.setBounds(150, 190, 200, 50);
        jp.add(playerPriceTextField);

        submitBtn = new JButton("Submit");
        submitBtn.setBounds(150, 260, 100, 40);
        submitBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                String name = playerNameTextField.getText().trim();
                String jersey = playerJerseyTextField.getText().trim();
                String price = playerPriceTextField.getText().trim();
                
                int stringToIntConvertedJersey=0;
                
             // Try parsing the user-entered jersey number once
                try {
                    stringToIntConvertedJersey = Integer.parseInt(jersey.trim());
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Invalid jersey number. Please enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
                    return; // exit the method early
                }

                boolean isDuplicate = false;

                // Step 1: Check for duplicate jersey number
                try (BufferedReader br = new BufferedReader(new FileReader("players.txt"))) {
                    String line;
                    while ((line = br.readLine()) != null) {
                        String[] parts = line.split(",");
                        int fStringToIntConvertedJersey = Integer.parseInt(parts[1].trim());
                        
                        if (parts.length >= 2 &&  (stringToIntConvertedJersey==fStringToIntConvertedJersey)) {
                            isDuplicate = true;
                            break;
                        }
                    }
                } catch (IOException e) {
                    System.out.println("Error while reading player file.");
                }

                // Step 2: Save only if not duplicate
                if (isDuplicate) {
                    JOptionPane.showMessageDialog(null, "Duplicate jersey number found!", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    try (FileWriter fw = new FileWriter("players.txt", true)) {
                        fw.write(name + "," + jersey + "," + price + "\n");
                        JOptionPane.showMessageDialog(null, "Player added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    } catch (IOException e) {
                        System.out.println("Error while saving player.");
                    }
                }
            }
        });

        jp.add(submitBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(270, 260, 100, 40);
        backBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                MenuPage mp = new MenuPage();
                jf.setVisible(false);
                mp.jf.setVisible(true);
            }
        });
        jp.add(backBtn);

        jf.add(jp);
    }
}

class RemovePlayerPage {
    JFrame jf;
    JPanel jp;
    JLabel playerJerseyLabel;
    JTextField playerJerseyTextField;
    JButton removeBtn;
    JButton backBtn;

    RemovePlayerPage() {
        jf = new JFrame("Remove Player Page");
        jf.setSize(600, 300);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        jp = new BackgroundPanel("bg.jpg"); // Custom background panel
        jp.setLayout(null);

        playerJerseyLabel = new JLabel("Jersey Number:");
        playerJerseyLabel.setBounds(50, 50, 120, 40);
        jp.add(playerJerseyLabel);

        playerJerseyTextField = new JTextField();
        playerJerseyTextField.setBounds(180, 50, 200, 40);
        jp.add(playerJerseyTextField);

        removeBtn = new JButton("Remove");
        removeBtn.setBounds(180, 110, 100, 40);
        removeBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                String jersey = playerJerseyTextField.getText().trim();
                boolean removed = false;

                if (jersey.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter a jersey number.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try {
                    int targetJersey = Integer.parseInt(jersey);

                    File inputFile = new File("players.txt");
                    File tempFile = new File("players_temp.txt");

                    BufferedReader reader = new BufferedReader(new FileReader(inputFile));
                    BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

                    String line;
                    while ((line = reader.readLine()) != null) {
                        String[] parts = line.split(",");
                        if (parts.length >= 2) {
                            try {
                                int fileJersey = Integer.parseInt(parts[1].trim());
                                if (fileJersey == targetJersey) {
                                    removed = true;
                                    continue; // skip this line
                                }
                            } catch (NumberFormatException e) {
                                // Skip malformed lines
                            }
                        }
                        writer.write(line + "\n");
                    }

                    reader.close();
                    writer.close();

                    if (inputFile.delete() && tempFile.renameTo(inputFile)) {
                        if (removed) {
                            JOptionPane.showMessageDialog(null, "Player removed successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            JOptionPane.showMessageDialog(null, "Player with this jersey number not found.", "Not Found", JOptionPane.WARNING_MESSAGE);
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Error updating player file.", "Error", JOptionPane.ERROR_MESSAGE);
                    }

                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Invalid jersey number. Please enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
                } catch (IOException e) {
                    JOptionPane.showMessageDialog(null, "File error occurred.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        jp.add(removeBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(290, 110, 100, 40);
        backBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                MenuPage mp = new MenuPage();
                jf.setVisible(false);
                mp.jf.setVisible(true);
            }
        });
        jp.add(backBtn);

        jf.add(jp);
    }
}


class ViewPlayersPage {
    JFrame jf;
    JPanel jp;
    JTextArea playersArea;
    JButton backBtn;

    ViewPlayersPage() {
        jf = new JFrame("View Players Page");
        jf.setSize(800, 500);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        jp = new BackgroundPanel("bg.jpg"); // Custom background panel
        jp.setLayout(null);

        File f = new File("players.txt");

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            String data = "";
            while ((line = br.readLine()) != null) {
                data += line + "\n";
            }
            playersArea = new JTextArea(data);
            playersArea.setBounds(50, 50, 700, 300);
            jp.add(playersArea);
        } catch (IOException ioe) {
            playersArea = new JTextArea("No players found.");
            playersArea.setBounds(50, 50, 700, 300);
            jp.add(playersArea);
        }

        backBtn = new JButton("Back");
        backBtn.setBounds(350, 370, 100, 40);
        backBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                MenuPage mp = new MenuPage();
                jf.setVisible(false);
                mp.jf.setVisible(true);
            }
        });
        jp.add(backBtn);

        jf.add(jp);
    }
}

    class BackgroundPanel extends JPanel {
        private Image backgroundImage;

        public BackgroundPanel(String imagePath) {
            backgroundImage = new ImageIcon(imagePath).getImage();
        }

        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
