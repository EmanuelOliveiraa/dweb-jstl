jsp
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"
language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="pt-br">

<head>
    <meta charset="UTF-8">
    <title>Gerenciamento de Pessoas - JSTL</title>
</head>

<body>

<h2>Gerenciamento de Pessoas com JSTL, Servlet e MySQL</h2>

<!-- Verifica se a lista está vazia -->
<c:choose>

    <c:when test="${empty listaPessoas}">
        <p>Nenhuma pessoa cadastrada até o momento.</p>
    </c:when>

    <c:otherwise>

        <table border="1" cellpadding="5">

            <tr>
                <th>ID</th>
                <th>Nome</th>
                <th>Nome com c:out</th>
                <th>Telefone</th>
                <th>Email</th>
                <th>Cidade</th>
                <th>Estado</th>
                <th>País</th>
                <th>Região</th>
                <th>Ações</th>
            </tr>

            <c:forEach var="p" items="${listaPessoas}" varStatus="status">

                <!-- Efeito Zebra Striping -->
                <tr style="${status.index % 2 == 0 ? 'background-color: #f2f2f2;' : ''}">

                    <td>${p.id}</td>

                    <!-- Teste 1: EL diretamente -->
                    <td>${p.nome}</td>

                    <!-- Teste 2: utilizando c:out -->
                    <td><c:out value="${p.nome}" /></td>

                    <td><c:out value="${p.telefone}" /></td>

                    <td><c:out value="${p.email}" /></td>

                    <!-- Cidade -->
                    <td>
                        <c:out value="${not empty p.cidade ? p.cidade.nome : '-'}" />
                    </td>

                    <!-- Estado -->
                    <td>
                        <c:out value="${not empty p.cidade and not empty p.cidade.estado ? p.cidade.estado.sigla : '-'}" />
                    </td>

                    <!-- País -->
                    <td>
                        <c:out value="${not empty p.cidade and not empty p.cidade.estado and not empty p.cidade.estado.pais ? p.cidade.estado.pais.nome : '-'}" />
                    </td>

                    <!-- Coluna Região -->
                    <td>
                        <c:choose>

                            <c:when test="${not empty p.cidade and p.cidade.nome == 'Manaus'}">
                                Capital
                            </c:when>

                            <c:when test="${not empty p.cidade}">
                                Interior
                            </c:when>

                            <c:otherwise>
                                Indefinida
                            </c:otherwise>

                        </c:choose>
                    </td>

                    <!-- Ações -->
                    <td>

                        <!-- URL de edição -->
                        <c:url var="urlEditar" value="pessoa">
                            <c:param name="acao" value="editar" />
                            <c:param name="id" value="${p.id}" />
                        </c:url>

                        <a href="${urlEditar}">Editar</a> |

                        <!-- Formulário de remoção via POST -->
                        <form method="POST" action="pessoa" style="display:inline;"
                              onsubmit="return confirm('Deseja realmente excluir ${p.nome}?');">

                            <input type="hidden" name="acao" value="remover" />

                            <input type="hidden" name="id" value="${p.id}" />

                            <button type="submit">Remover</button>

                        </form>

                    </td>

                </tr>

            </c:forEach>

        </table>

    </c:otherwise>

</c:choose>

<br>

<!-- URL para cadastrar nova pessoa -->
<c:url var="urlCadastrar" value="pessoa">
    <c:param name="acao" value="cadastrar" />
</c:url>

<a href="${urlCadastrar}">Cadastrar Nova Pessoa</a>

</body>
</html>