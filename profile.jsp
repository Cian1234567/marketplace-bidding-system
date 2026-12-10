<%@taglib uri="/struts-tags" prefix="s" %>
<html>
<body>
<p>Logged in as: <s:property value="#session.currentUser" default="Guest" /></p>
<p><a href="index.jsp">Home</a></p>
<h1>Profile</h1>
<p>Username: <s:property value="profile.username" /></p>
<p>Description: <s:property value="profile.description" /></p>
</body>
</html>
