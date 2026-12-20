<%@ page contentType="text/html;charset=UTF-8" %>
<html>
  <body>
    <h1>Envoi de fichier</h1>
    <form method="post" action="${pageContext.request.contextPath}/envoi" enctype="multipart/form-data">
      <input type="file" name="fichier"/>
      <button type="submit">Envoyer</button>
    </form>
  </body>
</html>
