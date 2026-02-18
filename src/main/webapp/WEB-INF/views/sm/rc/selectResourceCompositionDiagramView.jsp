<%--
    파일명    : selectResourceCompositionDiagramView.jsp
    프로그램명 : 자원 구성도 조회
    설 명     : 자원 구성도를 조회하는 화면
    작성자    : 송백호
    작성일    : 2025.02.27
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jstl/core_rt" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<c:set var="contextPath" value="${pageContext.request.contextPath}"/>

<div class="cont-wrap half-wrap">
    <div class="cont">
        <h3 class="title-lv3">EyesBox</h3>

        <div class="scroll-wrap">
            <div class="file-path">
                <c:if test='${not empty result}'>
                    <ul class="depth1">
                        <li>
                            <a href="javascript:void(0);">
                        <c:choose>
                            <c:when test='${result.ty eq "1"}'>
                                <i class="file-label a"></i>
                            </c:when>
                            <c:when test='${result.ty eq "2"}'>
                                <i class="file-label A"></i>
                            </c:when>
                            <c:when test='${result.ty eq "3"}'>
                                <i class="file-label cn"></i>
                            </c:when>
                            <c:when test='${result.ty eq "4"}'>
                                <i class="file-label c"></i>
                            </c:when>
                            <c:when test='${result.ty eq "5"}'>
                                <i class="file-label C"></i>
                            </c:when>
                            <c:when test='${result.ty eq "14"}'>
                                <i class="file-label N"></i>
                            </c:when>
                            <c:when test='${result.ty eq "16"}'>
                                <i class="file-label C"></i>
                            </c:when>
                            <c:when test='${result.ty eq "23"}'>
                                <i class="file-label s"></i>
                            </c:when>
                        </c:choose>
                                <span class="name" onclick="fnDetail(this)" data-id="<c:out value="${result.ri}"/>">${result.rn}</span>
                            </a>
                            <c:if test='${not empty result.childrenList}'>
                                <c:forEach items="${result.childrenList}" var="child">
                                    <c:set var="childNode" value="${child}" scope="request"/>
                                    <jsp:include page="treeNodeView.jsp">
                                        <jsp:param name="depth" value="2"/>
                                    </jsp:include>
                                </c:forEach>
                            </c:if>
                        </li>
                    </ul>
                </c:if>
            </div>
        </div>
    </div>
    <!-- /cont -->

    <div class="cont">
        <div class="gray-box">
            <h3 class="title-lv3">리소스 정보</h3>

            <div class="table-wrap">
                <table class="grid-list-b">
                    <colgroup>
                        <col width="30%"/>
                        <col/>
                    </colgroup>
                    <tbody id="resourceTbodyEl">
                    </tbody>
                </table>
            </div>
        </div>
    </div>
    <!-- /cont -->
</div>
<!-- .cont-wrap -->

<script>
    $(document).ready(function() {
        // root의 상세정보 세팅
        fnDetail();
    });

    // 자원의 상세 조회
    function fnDetail(el = null) {
        let ri = el ? el.dataset['id'] : '';

        cm.ajax({
            url : "<c:url value='/sm/rc/selectResourceDetailAjax.do'/>",
            data : {
                ri: ri
            }
        }, fnDetailSuccess);
    }

    // 자원 상세 조회에 성공했을 때 메서드
    function fnDetailSuccess(result) {
        let tbodyEl = document.getElementById('resourceTbodyEl');
        let tbodyElInnerHtml = '';
        for (const [key, value] of Object.entries(result.result)) {
            if (key != 'childrenList' && value) {
                let fullName = cm.getFullResourceName(key);
                tbodyElInnerHtml += `
                    <tr>
                `;
                if (fullName) {
                    tbodyElInnerHtml += `
                        <th>\${fullName} (\${key})</th>
                    `;
                } else {
                    tbodyElInnerHtml += `
                        <th>\${key}</th>
                    `;
                }
                tbodyElInnerHtml += `
                        <td>\${value}</td>
                    </tr>
                `;
            }
        }
        tbodyEl.innerHTML = tbodyElInnerHtml;
    }
</script>
