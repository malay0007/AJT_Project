<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Faculty Login</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">

<div class="container py-5" style="max-width: 500px;">
    <div class="card shadow-sm">
        <div class="card-body">

            <h3 class="mb-4 text-center">Faculty Login</h3>

            <form method="post" action="${pageContext.request.contextPath}/auth/login">
                <div class="mb-3">
                    <label class="form-label">Username</label>
                    <input class="form-control" name="username" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Password</label>
                    <input type="password" class="form-control" name="password" required>
                </div>

                <button class="btn btn-primary w-100">Login</button>
            </form>

            <!-- error box removed -->

        </div>
    </div>
</div>

</body>
</html>
