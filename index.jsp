<%@taglib uri="/struts-tags" prefix="s" %>
<html>
<body>
<p>Logged in as: <s:property value="#session.currentUser" default="Guest" /></p>
<p><a href="index.jsp">Home</a></p>
<h1>MarketPlace</h1>
<p><a href="register.jsp">Register</a></p>
<p><a href="login.jsp">Login</a></p>
<p><s:a href="logout.action">Logout</s:a></p>
<p><s:a href="myProfile.action">My profile</s:a></p>
<p><s:a href="viewUsers.action">View all users</s:a></p>
<p><a href="addItem.jsp">Add item for sale</a></p>
<p><s:a href="viewItems.action">View all items</s:a></p>
<p><s:a href="myBids.action">My bids</s:a></p>
</body>
</html>
