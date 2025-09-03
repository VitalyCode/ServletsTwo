import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class MainServlet extends HttpServlet {

    private Controller controller;
    @Override
    public void init(){

        final var repository = new Repository();
        final var service = new Service(repository);
        controller = new Controller(service);

        service.save(new Post(0, "Первый пост"));    // ID будет автоматически сгенерирован
        service.save(new Post(1, "Второй пост"));
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        resp.setContentType("/api/post");
        resp.getWriter().print("ok");
        /*
        *  Мы посмотрели, что можем создавать сервлеты,
        *  регистрировать их на определённые пути (или даже на
        *  шаблоны путей: сейчас в MainServlet обрабатывает все
        *  пути).
        */

        // Layers
        System.out.println("Слои которые будут отвечать за логику: \r\nContoller - прием запросов и подготовка ответов" +
                "\r\nService - бизнес-логика" +
                "\r\nRepository-хранение данных");

        try {

            final var path = req.getRequestURI(); // получаю путь к запроса
            final var method = req.getMethod(); // получаю метод запроса

            if(method.equals("GET")&&path.equals("/api/post")){

                controller.all(resp);
                return;
            }
            if (method.equals("GET") && path.matches("/api/posts/\\d+")) {
                final var id = Long.parseLong(path.substring(path.lastIndexOf("/") + 1)); // исправлено + 1
                controller.getById(id, resp);
                return;
            }
            if (method.equals("POST") && path.equals("/api/posts")) {
                controller.save(req.getReader(), resp);
                return;
            }
            if (method.equals("DELETE") && path.matches("/api/posts/\\d+")) {
                final var id = Long.parseLong(path.substring(path.lastIndexOf("/") + 1)); // исправлено + 1
                controller.removeById(id, resp);
                return;
            }
            if (method.equals("POST") && path.equals("/api/post")) {
                controller.save(req.getReader(), resp);
                return;
            }

        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
