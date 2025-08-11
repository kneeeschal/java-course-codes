import javax.swing.*;
import java.awt.event.*;
import java.awt.event.ActionListener;
import java.awt.*;
import java.sql.*;


class MovieRentalSystemGUI extends JFrame implements ActionListener {
     JLabel titleLabel, genreLabel, languageLabel, lengthLabel;
     JTextField titleField, genreField, languageField, lengthField;
     JButton okButton;

     public MovieRentalSystemGUI() {
         setTitle("Movie Rental System");
         setLayout(new GridLayout(5, 2, 10, 10));
         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         setSize(400, 200);

         titleLabel = new JLabel("Title:");
         titleField = new JTextField(20);
         add(titleLabel);
         add(titleField);

         genreLabel = new JLabel("Genre:");
         genreField = new JTextField(20);
         add(genreLabel);
         add(genreField);

         languageLabel = new JLabel("Language:");
         languageField = new JTextField(20);
         add(languageLabel);
         add(languageField);

         lengthLabel = new JLabel("Length (in minutes):");
         lengthField = new JTextField(20);
         add(lengthLabel);
         add(lengthField);

         okButton = new JButton("OK");
         okButton.addActionListener(this);
         add(okButton);

         setVisible(true);
     }

     public void actionPerformed(ActionEvent e) {
         if (e.getSource() == okButton) {
             try {
                 Class.forName("com.mysql.cj.jdbc.Driver");
                 Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/user", "root", "");

                 String query = "INSERT INTO Movies (Title, Genre, Language, Length) VALUES (?, ?, ?, ?)";
                 PreparedStatement stmt = con.prepareStatement(query);
                 stmt.setString(1, titleField.getText());
                 stmt.setString(2, genreField.getText());
                 stmt.setString(3, languageField.getText());
                 stmt.setInt(4, Integer.parseInt(lengthField.getText()));
                 stmt.executeUpdate();
                 con.close();
             } catch (SQLException ex) {
                 ex.printStackTrace();
                 ex.getMessage();
             }
             catch (ClassNotFoundException ex) {
                 ex.printStackTrace();
                 ex.getMessage();
             }
         }
     }

     public static void main(String[] args) {
         new MovieRentalSystemGUI();
     }
 }