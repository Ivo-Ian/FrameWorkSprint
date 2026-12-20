<%@ page contentType="text/html;charset=UTF-8" %>
<html>
  <body>
    <h1>Formulaire personne</h1>
    <form method="post" action="${pageContext.request.contextPath}/personne">
      <input name="pers.nom" placeholder="nom"/>
      <input name="pers.age" placeholder="age"/>
      <button type="submit">Envoyer</button>
    </form>
  </body>
</html>
