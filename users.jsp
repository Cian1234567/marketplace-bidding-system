<%@taglib uri="/struts-tags" prefix="s" %>
<html>
<body>
<p>Logged in as: <s:property value="#session.currentUser" default="Guest" /></p>
<p><a href="index.jsp">Home</a></p>
<h1>All users</h1>
<s:iterator value="users">
    <p><s:property value="username" />
    <s:url id="profileLink" action="viewProfile">
        <s:param name="username" value="username" />
    </s:url>
    <s:a href="%{profileLink}">View profile</s:a></p>
</s:iterator>
</body>
</html>
