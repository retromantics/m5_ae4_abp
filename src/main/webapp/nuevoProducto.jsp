<!DOCTYPE html>
<html>
<head>
    <title>Nuevo Producto</title>
</head>
<body>

<h2>Agregar Producto</h2>

<form action="ProductoServlet" method="post">
    Nombre: <input type="text" name="nombre" required><br><br>
    Precio: <input type="number" step="0.01" name="precio" required><br><br>
    Descripción:<br>
    <textarea name="descripcion"></textarea><br><br>
    <button type="submit">Guardar</button>
</form>

</body>
</html>
