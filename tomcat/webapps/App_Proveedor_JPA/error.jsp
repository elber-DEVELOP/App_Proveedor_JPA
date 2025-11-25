<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Error - Sabor Paisa</title>
    <link rel="stylesheet" href="css/styles.css">
</head>
<body>
    <div class="container">
        <div class="error-page">
            <div class="error-icon">⚠️</div>
            <h1>Ha ocurrido un error</h1>
            <p class="error-message">
                <%= request.getAttribute("javax.servlet.error.message") != null 
                    ? request.getAttribute("javax.servlet.error.message") 
                    : "Error no especificado" %>
            </p>
            <a href="proveedor?action=listar" class="btn btn-primary">Volver al inicio</a>
        </div>
    </div>
    
    <style>
        .error-page {
            background: white;
            padding: 60px;
            border-radius: 15px;
            text-align: center;
            margin-top: 50px;
            box-shadow: 0 5px 20px rgba(0,0,0,0.1);
        }
        
        .error-icon {
            font-size: 80px;
            margin-bottom: 20px;
        }
        
        .error-page h1 {
            color: var(--danger-color);
            margin-bottom: 20px;
        }
        
        .error-message {
            color: var(--text-light);
            margin-bottom: 30px;
        }
    </style>
</body>
</html>
