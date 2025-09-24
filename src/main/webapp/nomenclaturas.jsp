<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*" %>
<%@ page import="com.example.nomenclaturas.models.Nomenclatura" %>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
    int idGeneracion = (int) request.getAttribute("idGeneracion");
    List<Nomenclatura> nomenclaturas = (List<Nomenclatura>) request.getAttribute("nomenclaturas");
%>
<html>
<head>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="p-6 bg-gray-100">
<h1 class="text-2xl font-bold mb-4">Nomenclaturas</h1>


<button onclick="openModal('add')"
        class="bg-green-500 text-white px-4 py-2 rounded">Agregar</button>
<a href="http://localhost:8081/Nomenclaturas_war_exploded/" class="bg-blue-500 text-white px-4 py-2 rounded">Volver</a>

<table class="min-w-full mt-4 bg-white border rounded-lg shadow">
    <thead class="bg-gray-200">
    <tr>
        <th class="py-2 px-4">Nombre</th>
        <th class="py-2 px-4">Calificación</th>
        <th class="py-2 px-4">Acción</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="n" items="${nomenclaturas}">
        <tr class="border-t text-center">
            <td class="py-2 px-4">${n.nombre}</td>
            <td class="py-2 px-4">${n.calificacion}</td>
            <td class="py-2 px-4">
                <button onclick="openModal('edit', ${n.idNomenclatura}, '${n.nombre}', ${n.calificacion})"
                        class="bg-blue-500 text-white px-3 py-1 rounded">Editar</button>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>


<div id="modal" class="hidden fixed inset-0 bg-gray-900 bg-opacity-50 flex items-center justify-center">
    <div class="bg-white p-6 rounded shadow w-96">
        <h2 id="modalTitle" class="text-xl font-bold mb-4"></h2>
        <form method="post" action="NomenclaturaServlet">
            <input type="hidden" name="idGeneracion" value="<%=idGeneracion%>">
            <input type="hidden" name="idNomenclatura" id="idNomenclatura">
            <input type="hidden" name="action" id="action">

            <div class="mb-2">
                <label class="block">Nombre</label>
                <input type="text" name="nombre" id="nombre" class="w-full border px-2 py-1 rounded">
            </div>
            <div class="mb-2">
                <label class="block">Calificación</label>
                <input type="number" step="0.01" name="calificacion" id="calificacion" class="w-full border px-2 py-1 rounded">
            </div>
            <div class="flex justify-end space-x-2 mt-4">
                <button type="button" onclick="closeModal()" class="bg-gray-400 text-white px-4 py-2 rounded">Cancelar</button>
                <button type="submit" class="bg-green-500 text-white px-4 py-2 rounded">Guardar</button>
            </div>
        </form>
    </div>
</div>

<script>
    function openModal(action, id='', nombre='', calificacion='') {
        document.getElementById('modal').classList.remove('hidden');
        document.getElementById('action').value = action;
        document.getElementById('modalTitle').innerText = action === 'add' ? 'Agregar Nomenclatura' : 'Editar Nomenclatura';
        if (action === 'edit') {
            document.getElementById('idNomenclatura').value = id;
            document.getElementById('nombre').value = nombre;
            document.getElementById('calificacion').value = calificacion;
        } else {
            document.getElementById('idNomenclatura').value = '';
            document.getElementById('nombre').value = '';
            document.getElementById('calificacion').value = '';
        }
    }
    function closeModal() {
        document.getElementById('modal').classList.add('hidden');
    }
</script>
</body>
</html>
