package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import beans.Utilisateur;

/**
 * Classe DAO pour gérer les opérations CRUD sur les utilisateurs
 * Utilise une base de données MySQL via JDBC
 */
public class UtilisateurDao {

    // Paramètres de connexion à la base de données
    private String url = "jdbc:mysql://localhost:3306/gesuser4";
    private String user = "root";
    private String password = "";

    // Méthode pour obtenir une connexion
    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(url, user, password);
    }

    /**
     * Récupère la liste de tous les utilisateurs
     */
    public ArrayList<Utilisateur> list() {
        ArrayList<Utilisateur> liste = new ArrayList<>();
        try {
            Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM utilisateurs");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Utilisateur user = new Utilisateur();
                user.setId(rs.getInt("id"));
                user.setNom(rs.getString("nom"));
                user.setPrenom(rs.getString("prenom"));
                user.setLogin(rs.getString("login"));
                user.setPassword(rs.getString("password"));
                liste.add(user);
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return liste;
    }

    /**
     * Ajoute un nouvel utilisateur
     */
    public void ajouter(Utilisateur user) {
        try {
            Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO utilisateurs (nom, prenom, login, password) VALUES (?, ?, ?, ?)");
            ps.setString(1, user.getNom());
            ps.setString(2, user.getPrenom());
            ps.setString(3, user.getLogin());
            ps.setString(4, user.getPassword());
            ps.executeUpdate();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Récupère un utilisateur par son ID
     */
    public Utilisateur getById(int id) {
        Utilisateur user = null;
        try {
            Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(
                "SELECT * FROM utilisateurs WHERE id = ?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                user = new Utilisateur();
                user.setId(rs.getInt("id"));
                user.setNom(rs.getString("nom"));
                user.setPrenom(rs.getString("prenom"));
                user.setLogin(rs.getString("login"));
                user.setPassword(rs.getString("password"));
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return user;
    }

    /**
     * Met à jour un utilisateur existant
     */
    public void update(Utilisateur user) {
        try {
            Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(
                "UPDATE utilisateurs SET nom=?, prenom=?, login=?, password=? WHERE id=?");
            ps.setString(1, user.getNom());
            ps.setString(2, user.getPrenom());
            ps.setString(3, user.getLogin());
            ps.setString(4, user.getPassword());
            ps.setInt(5, user.getId());
            ps.executeUpdate();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Supprime un utilisateur par son ID
     */
    public void delete(int id) {
        try {
            Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM utilisateurs WHERE id = ?");
            ps.setInt(1, id);
            ps.executeUpdate();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Recherche des utilisateurs par nom, prénom ou login
     */
    public ArrayList<Utilisateur> search(String mot) {
        ArrayList<Utilisateur> liste = new ArrayList<>();
        try {
            Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(
                "SELECT * FROM utilisateurs WHERE nom LIKE ? OR prenom LIKE ? OR login LIKE ?");
            ps.setString(1, "%" + mot + "%");
            ps.setString(2, "%" + mot + "%");
            ps.setString(3, "%" + mot + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Utilisateur user = new Utilisateur();
                user.setId(rs.getInt("id"));
                user.setNom(rs.getString("nom"));
                user.setPrenom(rs.getString("prenom"));
                user.setLogin(rs.getString("login"));
                user.setPassword(rs.getString("password"));
                liste.add(user);
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return liste;
    }
}
