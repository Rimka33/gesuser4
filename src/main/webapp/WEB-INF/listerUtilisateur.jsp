<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="beans.Utilisateur" %>
<!DOCTYPE html>
<html>

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Liste des utilisateurs</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>

<body>
    <h1>Liste des utilisateurs</h1>

    <div class="container">
        <div style="margin-bottom: 20px;">
            <a href="add" class="btn btn-success">+ Ajouter un utilisateur</a>

            <form method="get" action="list">
                <input type="text" name="search" value="<%= request.getAttribute("search") %>">
                <button type="submit" class="btn btn-primary">Filtrer</button>
                <a href="list" class="btn btn-danger">Réinitialiser</a>
            </form>
        </div>

        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Nom</th>
                    <th>Prénom</th>
                    <th>Login</th>
                    <th>Password</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <%
                    ArrayList<Utilisateur> utilisateurs = (ArrayList<Utilisateur>) request.getAttribute("utilisateurs");
                    if (utilisateurs != null && !utilisateurs.isEmpty()) {
                        for (Utilisateur user : utilisateurs) {
                %>
                <tr>
                    <td><%= user.getId() %></td>
                    <td><%= user.getNom() %></td>
                    <td><%= user.getPrenom() %></td>
                    <td><%= user.getLogin() %></td>
                    <td><%= user.getPassword() %></td>
                    <td>
                        <div class="actions">
                            <a href="edit?id=<%= user.getId() %>" class="btn btn-primary">Modifier</a>
                            <a href="delete?id=<%= user.getId() %>" class="btn btn-danger"
                                onclick="return confirm('Êtes-vous sûr de vouloir supprimer cet utilisateur ?');">
                                Supprimer
                            </a>
                        </div>
                    </td>
                </tr>
                <% } } else { %>
                <tr>
                    <td colspan="6" class="info-message">Aucun utilisateur enregistré</td>
                </tr>
                <% } %>
            </tbody>
        </table>
    </div>
</body>

</html>
