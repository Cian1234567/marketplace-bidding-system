<%@taglib uri="/struts-tags" prefix="s" %>
<html>
<body>
<p>Logged in as: <s:property value="#session.currentUser" default="Guest" /></p>
<p><a href="index.jsp">Home</a></p>
<h1>Bids</h1>
<s:iterator value="bids">
    <p>Item: <s:property value="itemName" /> |
    Bidder: <s:property value="bidder" /> |
    Amount: <s:property value="amount" /></p>
</s:iterator>
</body>
</html>
