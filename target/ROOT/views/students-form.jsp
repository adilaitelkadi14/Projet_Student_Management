<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head><title>Formulaire etudiant</title></head>
<body>
  <h2>${empty student ? "Ajouter" : "Modifier"} un etudiant</h2>
  <!-- ✅ CORRECT — chemin absolu avec contextPath -->
<form method="post" action="${pageContext.request.contextPath}/students">
    <input type="hidden" name="action" value="${empty student ? 'add' : 'update'}"/>
    <c:if test="${not empty student}">
      <input type="hidden" name="id" value="${student.id}"/>
    </c:if>
    Prenom : <input type="text" name="firstName" value="${student.firstName}" required/><br/>
    Nom    : <input type="text" name="lastName"  value="${student.lastName}"  required/><br/>
    Email  : <input type="email" name="email"    value="${student.email}"     required/><br/>
    Age    : <input type="number" name="age"     value="${student.age}"       required/><br/>
    <button type="submit">Enregistrer</button>
    <a href="students?action=list">Annuler</a>
  </form>
</body>
</html>
