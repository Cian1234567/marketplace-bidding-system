<%@taglib uri="/struts-tags" prefix="s" %>
<html>
<body>
<p>Logged in as: <s:property value="#session.currentUser" default="Guest" /></p>
<p><a href="index.jsp">Home</a></p>
<h1>Login</h1>
<s:form action="login">
    <s:textfield name="username" label="Username" />
    <s:password name="password" label="Password" />
    <s:submit />
</s:form>
</body>
</html>
