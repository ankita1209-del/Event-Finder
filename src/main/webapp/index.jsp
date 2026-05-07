<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Event Finder</title>
    <link rel="stylesheet" href="css/style.css">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap" rel="stylesheet">
</head>
<body>

<div class="container">
    <h1 class="logo">Event Finder</h1>
    <p class="subtitle">Find the best events near you</p>

    <form action="events" method="post" class="form-box">
        <input type="text" name="city" placeholder="Enter city" required>

        <select name="category">
            <option value="">All Categories</option>
            <option value="Music">Music</option>
            <option value="Tech">Tech</option>
            <option value="Sports">Sports</option>
            <option value="Business">Business</option>
        </select>

        <button type="submit">Search Events</button>
    </form>
</div>

</body>
</html>