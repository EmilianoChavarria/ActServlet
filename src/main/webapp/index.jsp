<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%@ page import="com.example.nomenclaturas.models.Generacion" %>
<%
    List<Generacion> generaciones = (List<Generacion>) request.getAttribute("generaciones");
%>
<html>
<head>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="p-6 bg-gray-100">
<h1 class="text-2xl font-bold mb-4">Generaciones</h1>
<table class="min-w-full bg-white border rounded-lg shadow">
    <thead class="bg-gray-200">
    <tr>
        <th class="py-2 px-4">Nombre</th>
        <th class="py-2 px-4">Mes</th>
        <th class="py-2 px-4">Año</th>
        <th class="py-2 px-4">Acción</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="g" items="${generaciones}">
        <tr class="border-t text-center">
            <td class="py-2 px-4">${g.nombreGeneracion}</td>
            <td class="py-2 px-4">${g.mes}</td>
            <td class="py-2 px-4">${g.anio}</td>
            <td class="py-2 px-4">
                <a href="NomenclaturaServlet?idGeneracion=${g.idGeneracion}"
                   class="text-blue-600 hover:underline">👁 Ver</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>
