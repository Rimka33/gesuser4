package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;

import beans.Utilisateur;
import dao.UtilisateurDao;

/**
 * Servlet pour lister tous les utilisateurs
 */
@WebServlet("/list")
public class ListUser extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Instance du DAO
    private UtilisateurDao dao = new UtilisateurDao();

    /**
     * Traite les requêtes GET pour afficher la liste des utilisateurs
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Récupérer le filtre saisi par l'utilisateur
        String search = request.getParameter("search");
        if (search == null) {
            search = "";
        }

        ArrayList<Utilisateur> listeUtilisateurs;

        if (!search.isEmpty()) {
            listeUtilisateurs = dao.search(search);
        } else {
            listeUtilisateurs = dao.list();
        }

        // Passer la liste et le filtre à la JSP
        request.setAttribute("utilisateurs", listeUtilisateurs);
        request.setAttribute("search", search);

        // Rediriger vers la page JSP
        request.getRequestDispatcher("/WEB-INF/listerUtilisateur.jsp").forward(request, response);
    }
}
