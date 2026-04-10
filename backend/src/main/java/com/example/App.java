package com.example;

import static spark.Spark.*;
import com.google.gson.Gson;
import java.sql.*;
import java.util.*;

public class App {
    static Connection conn;
    static Gson gson = new Gson();

    public static void main(String[] args) throws Exception {
        String dbHost = System.getenv().getOrDefault("DB_HOST", "localhost");
        String dbPort = System.getenv().getOrDefault("DB_PORT", "5432");
        String dbName = System.getenv().getOrDefault("DB_NAME", "webappdb");
        String dbUser = System.getenv().getOrDefault("DB_USER", "postgres");
        String dbPass = System.getenv().getOrDefault("DB_PASSWORD", "postgres");
        String jdbcUrl = String.format("jdbc:postgresql://%s:%s/%s", dbHost, dbPort, dbName);

        Class.forName("org.postgresql.Driver");
        conn = DriverManager.getConnection(jdbcUrl, dbUser, dbPass);
        createTableIfNotExist();

        port(Integer.parseInt(System.getenv().getOrDefault("PORT", "4567")));
        staticFiles.location("/static");

        get("/api/health", (req, res) -> {
            res.type("application/json");
            return gson.toJson(Collections.singletonMap("status", "ok"));
        });

        get("/api/medicines", (req, res) -> {
            res.type("application/json");
            List<Map<String, Object>> rows = new ArrayList<>();
            try (PreparedStatement st = conn.prepareStatement("SELECT id, name, quantity FROM medicines ORDER BY id")) {
                ResultSet rs = st.executeQuery();
                while (rs.next()) {
                    Map<String, Object> m = new HashMap<>();
                    m.put("id", rs.getInt("id"));
                    m.put("name", rs.getString("name"));
                    m.put("quantity", rs.getInt("quantity"));
                    rows.add(m);
                }
            } catch (SQLException e) {
                res.status(500);
                return gson.toJson(Collections.singletonMap("error", e.getMessage()));
            }
            return gson.toJson(rows);
        });

        post("/api/medicine", (req, res) -> {
            res.type("application/json");
            Map body = gson.fromJson(req.body(), Map.class);
            String name = (String) body.get("name");
            Number qn = (Number) body.get("quantity");
            int qty = qn == null ? 0 : qn.intValue();
            try (PreparedStatement st = conn.prepareStatement("INSERT INTO medicines(name,quantity) VALUES(?,?)")) {
                st.setString(1, name);
                st.setInt(2, qty);
                st.executeUpdate();
            } catch (SQLException e) {
                res.status(500);
                return gson.toJson(Collections.singletonMap("error", e.getMessage()));
            }
            res.status(201);
            return gson.toJson(Collections.singletonMap("status", "created"));
        });
    }

    static void createTableIfNotExist() throws SQLException {
        try (Statement st = conn.createStatement()) {
            st.execute("CREATE TABLE IF NOT EXISTS medicines (id SERIAL PRIMARY KEY, name VARCHAR(255) NOT NULL, quantity INTEGER NOT NULL DEFAULT 0)");
        }
    }
}
