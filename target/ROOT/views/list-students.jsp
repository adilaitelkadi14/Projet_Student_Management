<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head><title>Liste des etudiants</title></head>
<body>
  <h2>Liste des etudiants</h2>
  <a href="students?action=new">Ajouter un etudiant</a>
  <table border="1">
    <tr><th>ID</th><th>Prenom</th><th>Nom</th><th>Email</th><th>Age</th><th>Actions</th></tr>
    <c:forEach var="s" items="${students}">
      <tr>
        <td>${s.id}</td>
        <td>${s.firstName}</td>
        <td>${s.lastName}</td>
        <td>${s.email}</td>
        <td>${s.age}</td>
        <td>
          <a href="students?action=edit&id=${s.id}">Modifier</a> |
          <a href="students?action=delete&id=${s.id}"
             onclick="return confirm('Supprimer ?')">Supprimer</a>
        </td>
      </tr>
    </c:forEach>
  </table>
</body>
</html>
