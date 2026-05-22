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
 * Servlet pour modifier un utilisateur existant
 */
@WebServlet("/edit")
public class EditUser extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Instance du DAO
    private UtilisateurDao dao = new UtilisateurDao();

    /**
     * Affiche le formulaire de modification pré-rempli
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Récupérer l'ID de l'utilisateur à modifier
        int id = Integer.parseInt(request.getParameter("id"));

        // Récupérer l'utilisateur depuis le DAO
        Utilisateur utilisateur = dao.getById(id);

        // Passer l'utilisateur à la JSP
        request.setAttribute("utilisateur", utilisateur);

        // Rediriger vers le formulaire de modification
        request.getRequestDispatcher("/WEB-INF/modifierUtilisateur.jsp").forward(request, response);
    }

    /**
     * Traite la soumission du formulaire de modification
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Récupérer les données du formulaire
        int id = Integer.parseInt(request.getParameter("id"));
        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String login = request.getParameter("login");
        String password = request.getParameter("password");

        // Créer un utilisateur avec les nouvelles données
        Utilisateur utilisateurModifie = new Utilisateur();
        utilisateurModifie.setId(id);
        utilisateurModifie.setNom(nom);
        utilisateurModifie.setPrenom(prenom);
        utilisateurModifie.setLogin(login);
        utilisateurModifie.setPassword(password);

        // Mettre à jour l'utilisateur via le DAO
        dao.update(utilisateurModifie);

        // Rediriger vers la liste des utilisateurs
        response.sendRedirect("list");
    }
}
