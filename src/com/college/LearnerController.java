package com.college;

import javafx.collections.*;
import javafx.scene.control.*;
import java.sql.*;

public class LearnerController {

    private TableView<Learner> table;

    public LearnerController(TableView<Learner> table) {
        this.table = table;
    }

    // READ
    public void loadLearners() {
        ObservableList<Learner> list = FXCollections.observableArrayList();
        String sql = "SELECT * FROM learner_info";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Learner(
                        rs.getInt("learner_id"),
                        rs.getString("full_name"),
                        rs.getString("course"),
                        rs.getString("contact_email")
                ));
            }
            table.setItems(list);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // INSERT
    public void addLearner(String name, String course, String email) {
        String sql = """
            INSERT INTO learner_info (full_name, course, contact_email)
            VALUES (?, ?, ?)
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, course);
            ps.setString(3, email);
            ps.executeUpdate();
            loadLearners();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteLearner(int id) {
        String sql = "DELETE FROM learner_info WHERE learner_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            loadLearners();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
