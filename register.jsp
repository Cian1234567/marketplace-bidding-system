<%@taglib uri="/struts-tags" prefix="s" %>
<html>
<body>
<p>Logged in as: <s:property value="#session.currentUser" default="Guest" /></p>
<p><a href="index.jsp">Home</a></p>
<h1>Register</h1>
<s:form action="register">
    <s:textfield name="username" label="Username" />
    <s:password name="password" label="Password" />
    <s:textfield name="description" label="Description" />
    <s:submit />
</s:form>
</body>
</html>
