import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.sql.*;
import java.util.*;

@WebServlet("/events")
public class EventServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String city = request.getParameter("city");
        String category = request.getParameter("category");

        if (city != null) {
            city = city.trim();
        }

        List<String[]> events = new ArrayList<>();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/eventdb",
                "root",
                "Ankita@123"
            );

            String query;

            if (category == null || category.equals("")) {
                query = "SELECT * FROM events WHERE LOWER(city) LIKE LOWER(?)";
            } else {
                query = "SELECT * FROM events WHERE LOWER(city) LIKE LOWER(?) AND LOWER(category)=LOWER(?)";
            }

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, "%" + city + "%");

            if (category != null && !category.equals("")) {
                ps.setString(2, category);
            }

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String[] e = new String[6];
                e[0] = rs.getString("title");
                e[1] = rs.getString("city");
                e[2] = rs.getString("category");
                e[3] = rs.getString("location");
                e[4] = rs.getString("event_time");
                e[5] = rs.getString("ticket_price");
                events.add(e);
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        request.setAttribute("events", events);
        RequestDispatcher rd = request.getRequestDispatcher("events.jsp");
        rd.forward(request, response);
    }
}