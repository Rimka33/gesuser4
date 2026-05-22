package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import dao.UtilisateurDao;

/**
 * Servlet pour supprimer un utilisateur
 */
@WebServlet("/delete")
public class DeleteUser extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Instance du DAO
    private UtilisateurDao dao = new UtilisateurDao();

    /**
     * Traite la suppression d'un utilisateur
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Récupérer l'ID de l'utilisateur à supprimer
        int id = Integer.parseInt(request.getParameter("id"));

        // Supprimer l'utilisateur via le DAO
        dao.delete(id);

        // Rediriger vers la liste des utilisateurs
        response.sendRedirect("list");
    }
}
