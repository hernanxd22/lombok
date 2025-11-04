package org.example.servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.data.PedidoRepository;
import org.example.dto.PedidoDTO;
import org.example.modelo.Pedido;
import org.example.mapper.MapperUtil;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@WebServlet("/api/pedidos/*")
public class PedidoServlet extends HttpServlet {

    private final PedidoRepository repository = new PedidoRepository();
    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        response.setHeader("Access-Control-Allow-Origin", "*");

        String pathInfo = request.getPathInfo();

        try {
            if (pathInfo == null || pathInfo.equals("/")) {
                List<Pedido> pedidos = repository.findAll();
                List<PedidoDTO> dtoList = pedidos.stream()
                        .map(MapperUtil::toPedidoDTO)
                        .collect(Collectors.toList());
                mapper.writeValue(response.getWriter(), dtoList);

            } else {
                String idStr = pathInfo.substring(1);
                Long id = Long.parseLong(idStr);

                Optional<Pedido> pedidoOpt = repository.findById(id);

                if (pedidoOpt.isPresent()) {
                    PedidoDTO dto = MapperUtil.toPedidoDTO(pedidoOpt.get());
                    mapper.writeValue(response.getWriter(), dto);
                } else {
                    response.setStatus(HttpServletResponse.SC_NOT_FOUND); // 404
                    response.getWriter().write("{\"error\": \"Pedido no encontrado\"}");
                }
            }
        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST); // 400
            response.getWriter().write("{\"error\": \"ID de pedido inválido\"}");
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR); // 500
            response.getWriter().write("{\"error\": \"Error interno del servidor\"}");
            e.printStackTrace();
        }
    }
}