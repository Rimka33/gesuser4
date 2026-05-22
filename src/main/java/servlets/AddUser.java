package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import beans.Utilisateur;
import dao.UtilisateurDao;

/**
 * Servlet pour ajouter un nouvel utilisateur
 */
@WebServlet("/add")
public class AddUser extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Instance du DAO
    private UtilisateurDao dao = new UtilisateurDao();

    /**
     * Affiche le formulaire d'ajout
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Rediriger vers le formulaire d'ajout
        request.getRequestDispatcher("/WEB-INF/ajouterUtilisateur.jsp").forward(request, response);
    }

    /**
     * Traite la soumission du formulaire d'ajout
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Récupérer les données du formulaire
        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String login = request.getParameter("login");
        String password = request.getParameter("password");

        // Créer un nouvel utilisateur
        Utilisateur nouvelUtilisateur = new Utilisateur();
        nouvelUtilisateur.setNom(nom);
        nouvelUtilisateur.setPrenom(prenom);
        nouvelUtilisateur.setLogin(login);
        nouvelUtilisateur.setPassword(password);

        // Ajouter l'utilisateur via le DAO
        dao.ajouter(nouvelUtilisateur);

        // Rediriger vers la liste des utilisateurs
        response.sendRedirect("list");
    }
}
