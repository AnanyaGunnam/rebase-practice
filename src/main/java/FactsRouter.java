import java.sql.SQLException;

class FactsRouter {

    private final FactDatabase database;

    FactsRouter(FactDatabase database) {
        this.database = database;
    }

    Response route(String method, String path, String body) throws SQLException {
        // The other routes are left out of this practice repository.
        return new Response(404, new ErrorBody("not found"), null);
    }
}
