<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html>
<head>
    <title>Danh sach don hang</title>
</head>
<body>

<h2>
    Xin chao, <c:out value="${sessionScope.loggedUser}" />!
    Vai tro: <c:out value="${sessionScope.role}" />
</h2>

<a href="<c:url value='/logout' />">Dang xuat</a>

<table border="1">
    <tr>
        <th>Ma don</th>
        <th>San pham</th>
        <th>Tong tien</th>
        <th>Ngay dat</th>
    </tr>

    <c:forEach var="o" items="${orders}">
        <tr>
            <td><c:out value="${o.id}" /></td>
            <td><c:out value="${o.productName}" /></td>
            <td>
                <fmt:formatNumber value="${o.totalPrice}" type="currency" currencySymbol="VND " />
            </td>
            <td>
                <fmt:formatDate value="${o.orderDate}" pattern="dd/MM/yyyy" />
            </td>
        </tr>
    </c:forEach>
</table>

<p>
    Tong luot xem don hang toan he thong:
    <c:out value="${applicationScope.totalViewCount}" />
</p>

</body>
</html>
