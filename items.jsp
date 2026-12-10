<%@taglib uri="/struts-tags" prefix="s" %>
<html>
<body>
<p>Logged in as: <s:property value="#session.currentUser" default="Guest" /></p>
<p><a href="index.jsp">Home</a></p>
<h1>Items for sale</h1>
<s:iterator value="items">
    <p>Item ID: <s:property value="id" /></p>
    <p>Name: <s:property value="name" /></p>
    <p>Description: <s:property value="description" /></p>
    <p>Suggested price: <s:property value="price" /></p>
    <p>Seller: <s:property value="seller" /></p>
    <s:form action="makeBid">
        <s:hidden name="itemId" value="%{id}" />
        <s:textfield name="amount" label="Bid amount" />
        <s:submit value="Make bid" />
    </s:form>
    <s:url id="bidLink" action="itemBids">
        <s:param name="itemId" value="id" />
    </s:url>
    <s:a href="%{bidLink}">View all bids on item</s:a>
    <hr />
</s:iterator>
</body>
</html>
