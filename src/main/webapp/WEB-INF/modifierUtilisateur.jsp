<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Modifier un utilisateur</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>

<body>
    <h1>Modifier un utilisateur</h1>

    <div class="container">
        <a href="list" class="back-link">← Retour à la liste</a>

        <form action="edit" method="post">
            <input type="hidden" name="id" value="${utilisateur.id}">

            <div class="form-group">
                <label for="nom">Nom :</label>
                <input type="text" id="nom" name="nom" value="${utilisateur.nom}" required>
            </div>

            <div class="form-group">
                <label for="prenom">Prénom :</label>
                <input type="text" id="prenom" name="prenom" value="${utilisateur.prenom}" required>
            </div>

            <div class="form-group">
                <label for="login">Login :</label>
                <input type="text" id="login" name="login" value="${utilisateur.login}" required>
            </div>

            <div class="form-group">
                <label for="password">Password :</label>
                <input type="password" id="password" name="password" value="${utilisateur.password}" required>
            </div>

            <div class="btn-group">
                <button type="submit" class="btn btn-primary">Modifier</button>
                <a href="list" class="btn btn-secondary">Annuler</a>
            </div>
        </form>
    </div>
</body>

</html>
