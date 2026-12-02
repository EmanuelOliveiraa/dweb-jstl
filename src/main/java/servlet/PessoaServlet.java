
package servlet;

import dao.PessoaDAO;
import dao.CidadeDAO;
import model.Cidade;
import model.Pessoa;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

public class PessoaServlet extends HttpServlet {

    private PessoaDAO pessoaDAO = new PessoaDAO();
    private CidadeDAO cidadeDAO = new CidadeDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String acao = req.getParameter("acao");

        if (acao == null) {
            acao = "listar";
        }

        try {
            if (acao.equals("listar")) {

                req.setAttribute("listaPessoas", pessoaDAO.listar());
                req.getRequestDispatcher("pessoas.jsp").forward(req, resp);

            } else if (acao.equals("cadastrar")) {

                req.setAttribute("listaCidades", cidadeDAO.listar());
                req.getRequestDispatcher("cadastro.jsp").forward(req, resp);

            } else if (acao.equals("editar")) {

                int id = Integer.parseInt(req.getParameter("id"));

                req.setAttribute("pessoa", pessoaDAO.buscarPorId(id));
                req.setAttribute("listaCidades", cidadeDAO.listar());

                req.getRequestDispatcher("cadastro.jsp").forward(req, resp);
            } else if (acao.equals("remover")) {

                String idParam = req.getParameter("id");

                try {
                    if (idParam != null && !idParam.trim().isEmpty()) {
                        int id = Integer.parseInt(idParam);
                        pessoaDAO.remover(id);
                    }

                    resp.sendRedirect("pessoa?acao=listar");

                } catch (NumberFormatException e) {

                    resp.sendRedirect("pessoa?acao=listar");

                }
            }

        } catch (SQLException e) {
            throw new ServletException("Erro ao listar pessoas", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String acao = req.getParameter("acao");

        if ("salvar".equals(acao)) {

            String idParam = req.getParameter("id");
            String nome = req.getParameter("nome");
            String telefone = req.getParameter("telefone");
            String email = req.getParameter("email");
            String cidadeIdParam = req.getParameter("cidadeId");

            // Validação do campo nome
            if (nome == null || nome.trim().isEmpty()) {

                req.setAttribute("erro", "O nome é obrigatório!");

                try {
                    // Preserva os dados digitados
                    Pessoa pessoa = new Pessoa();
                    pessoa.setNome(nome);
                    pessoa.setTelefone(telefone);
                    pessoa.setEmail(email);

                    if (idParam != null && !idParam.trim().isEmpty()) {
                        pessoa.setId(Integer.parseInt(idParam));

                        if (req.getParameter("cidadeId") != null
                                && !req.getParameter("cidadeId").isEmpty()) {

                            Cidade cidade = new Cidade();
                            cidade.setId(Integer.parseInt(cidadeIdParam));
                            pessoa.setCidade(cidade);
                        }
                    }

                    req.setAttribute("pessoa", pessoa);
                    req.setAttribute("listaCidades", cidadeDAO.listar());

                    req.getRequestDispatcher("cadastro.jsp").forward(req, resp);
                    return;

                } catch (SQLException e) {
                    throw new ServletException("Erro ao carregar cidades", e);
                }
            }

            Pessoa pessoa = new Pessoa();

            pessoa.setNome(nome.trim());
            pessoa.setTelefone(telefone);
            pessoa.setEmail(email);

            // Cidade opcional
            if (cidadeIdParam != null && !cidadeIdParam.isEmpty()) {
                Cidade cidade = new Cidade();
                cidade.setId(Integer.parseInt(cidadeIdParam));
                pessoa.setCidade(cidade);
            }

            try {

                if (idParam != null && !idParam.trim().isEmpty()) {

                    pessoa.setId(Integer.parseInt(idParam));
                    pessoaDAO.atualizar(pessoa);

                } else {

                    pessoaDAO.inserir(pessoa);
                }

                // Post-Redirect-Get
                resp.sendRedirect("pessoa?acao=listar");

            } catch (SQLException e) {
                throw new ServletException(
                        "Erro ao salvar pessoa no banco de dados", e);
            }
        }
    }
}
