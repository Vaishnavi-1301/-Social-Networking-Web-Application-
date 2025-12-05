<%@page contentType="text/html;charset=UTF-8" language="java"%>
<%@page import="main.java.com.friendlinks.models.User" %>
<html>
<head>
    <style>
        .welcome-name {
            float:left;
        }

        .logout-btn {
            float: right;
            margin: 0;
            margin-top: 0.50px;
            padding: 5px 15px;
            background-color: #f44336;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
        }
        .logout-btn:hover {
            background-color: #d32f2f;
        }

        /* Header container */
        header {
            background-color: lightblue;
            color: white;
            padding: 8px;
            text-align: center;
            font-size: 24px;
            border:2px solid black;
        }

        .container {
            display: flex;
            height: 100vh; /* full page height */
            width: 100%;
            border: 1px solid black;
            text-align: center;
        }
        .left
         {
             border: 1px solid black;
             padding: 20px;
             height: 100vh;
         }
         .middle
         {
             border: 1px solid black;
             padding: 20px;
             height: 100vh;
         }


         .right {
            border: 1px solid black;
            padding: 20px;
            height: 100vh;

        }
        .left   { flex: 1; background: lightblue; }
        .middle { flex: 3; background: lightblue; overflow-y: auto; }
        .right  { flex: 1; background: lightblue; }

        .box1
         {
            background-color: lightblue;
            border: 1px solid black;
            border-radius: 8px;
            padding: 10px;
            margin-bottom: 15px; /* space between boxes */
            text-align: center;
        }

        /* Profile inside left container */
        .profile {
            display: flex;
            flex-direction: column;   /* stack image + name */
            align-items: center;      /* center horizontally */
            margin-top: 20px;
        }
        .profile-pic {
            width: 80px;
            height: 80px;
            border-radius: 50%;   /* round image */
            object-fit: cover;
            border: 2px solid #4CAF50;
            margin-bottom: 10px;
        }

        .search-container {
            flex: 1;
            display: flex;
            justify-content:center;
            margin: 0 20px;
            padding-top:30px;
        }
        .search-container input[type="text"] {
            padding: 5px 10px;
            width:30%;
            border-radius: 4px 0 0 4px;
            border: none;
            outline: none;
        }
        .search-container button {
            padding: 5px 10px;
            border: none;
            background-color: lightblue;
            color: white;
            border-radius: 0 4px 4px 0;
            cursor: pointer;
        }
    </style>
</head>

<body bgcolor="lightblue">

<header>
    <div class="welcome-name">
        <h3>Welcome
        <%
           User user =(User) session.getAttribute("user");
           if(user != null) {
               out.println(user.getFirstName());
           } else {
               out.println("Name not available");
           }
        %>
        </h3>
    </div>

    <div class="search-container">
        <input type="text" placeholder="Search...">
        <button type="submit">Search</button>
    </div>

    <form action="logout" method="get">
        <button type="submit" class="logout-btn">Logout</button>
    </form>
</header>

<div class="container">
    <!-- Left container with profile -->
    <div class="left">
        <h2 style="text-align: center; margin-top: 0;">Profile</h2>
        <div class="profile">
            <img src="Profile.png" alt="Profile Picture" class="profile-pic">
            <h3>
               <%= (user != null) ? user.getFirstName() + " " + user.getLastName() : "Name not available" %>
            </h3>
        </div>
    </div>

    <!-- Middle container -->
    <div class="middle">
        <h2>New Post</h2>

    </div>

    <!-- Right container -->
    <div class="right">
        <h2>Connections</h2>
        <div class="box1">
            <p> Box 1</p>
        </div>

         <div class= "box1">
            <p> Box 2</p>
         </div>

         <div class= "box1">
            <p> Box 3</p>
         </div>

         <div class= "box1">
            <p> Box 4</p>
         </div>

         <div class= "box1">
            <p> Box 5</p>
         </div>



</div>

</body>
</html>
