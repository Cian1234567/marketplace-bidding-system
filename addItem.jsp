<%@taglib uri="/struts-tags" prefix="s" %>
<html>
<body>
<p>Logged in as: <s:property value="#session.currentUser" default="Guest" /></p>
<p><a href="index.jsp">Home</a></p>
<h1>Add item for sale</h1>
<s:form action="addItem">
    <s:textfield name="name" label="Item name" />
    <s:textfield name="description" label="Description" />
    <s:textfield name="price" label="Suggested price" />
    <s:submit />
</s:form>
</body>
</html>
