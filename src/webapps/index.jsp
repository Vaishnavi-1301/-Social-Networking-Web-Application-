<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<html>
<head>
  <style>
  .split
  {
    height:100%;
    width:50%;
    border: 0.5px solid "lightblue";
    position: fixed;
    z-index: 1;
    top: 0;
    overflow-x: hidden;
    padding-top: 20px;
  }

  .left
  {
    left: 0;
  }

  .right
  {
    right: 0;
  }

  .center
  {
    position: absolute;
    top: 50%;
    left: 50%;
    transform: translate(-50%, -50%);
  }
  </style>
</head>
<body bgcolor="lightblue">
<div>
    <h2 align="center">Welcome to FriendLinks</h2>
</div>
<div class="split left">
    <div class="center">
        <form method="POST" action="signup">
            <table cellspacing="5" cellpadding="5">
               <tr>
                   <td>
                        <label for=firstName>First Name: </label>
                   </td>
                   <td>
                        <input type="text" name="firstName" id="firstName">
                   </td>
               </tr>

               <tr>
                   <td>
                        <label for=lastName>Last Name: </label>
                   </td>
                   <td>
                        <input type="text" name="lastName" id="lastName">
                   </td>
               </tr>

               <tr>
                   <td>
                        <label for="email">Email: </label>
                   </td>
                   <td>
                        <input type="email" name="email" id="email">
                   </td>
               </tr>

               <tr>
                    <td>
                        <label for="dob">DOB: </label>
                    </td>
                    <td>
                        <input type="date" name="dob" id="dob">
                    </td>
               </tr>

               <tr>
                    <td>
                        <label for="gender">Gender: </label>
                    </td>
                    <td>
                        <input type="radio" name="gender" value="Male" id="male">
                        <label for="male">Male: </label>

                        <input type="radio" name="gender" value="Female" id="female">
                        <label for="female">Female: </label>
                    </td>
                </tr>


               <tr>
                    <td>
                        <label for="password">Password: </label>
                    </td>
                    <td>
                        <input type="password" name="password" id="password">
                    </td>
               </tr>

               <tr>
                    <td colspan="2" align="center">
                        <input type="submit" value="Sign Up">
                    </td>
               </tr>

             </table>
        </form>
     </div>
</div>

<%
    String msg = (String) request.getAttribute("errorMsg");
%>
<div class="split right">
    <div class="center">
        <form action="signin" method="post">
            <table>
                <tr>
                    <td>
                        <br>
                        <label for="username">User Name: </label>
                    </td>
                    <td>
                        <br>
                        <input type="text" id="username" name="username" placeholder="Enter email id">
                    </td>
                </tr>

                <tr>
                    <td>
                        <br>
                        <label for="password">Password: </label>
                    </td>
                    <td>
                        <br>
                        <input type="password" id="password" name="password">
                    </td>
                </tr>
                <tr>
                    <td colspan="2" align="center">
                        <input type="submit" value="Sign In">
                    <td>
                </tr>
                <%
                        if(msg != null)
                        {
                 %>               <tr>
                                      <td colspan="2" align="center">
                                      <p style="color: red;"><%=msg%></p>
                                      </td>
                                </tr>
                 <%
                        }
                %>

            </table>
        </form
    </div>
</div>
</body>
</html>