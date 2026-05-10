package com.pharmacy.inventory.repository;

import com.pharmacy.inventory.model.Medicine;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

@SuppressWarnings("unused")
@Repository
public class MedicineRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private final RowMapper<Medicine> medicineRowMapper = new RowMapper<Medicine>() {
        @Override
        public Medicine mapRow(ResultSet rs, int rowNum) throws SQLException {
            Medicine medicine = new Medicine();
            medicine.setId(rs.getLong("id"));
            medicine.setName(rs.getString("name"));
            medicine.setManufacturer(rs.getString("manufacturer"));
            medicine.setPrice(rs.getDouble("price"));
            medicine.setQuantity(rs.getInt("quantity"));
            medicine.setExpiryDate(rs.getDate("expiry_date") != null ? 
                rs.getDate("expiry_date").toLocalDate() : null);
            medicine.setDescription(rs.getString("description"));
            return medicine;
        }
    };

    public List<Medicine> findAll() {
        String sql = "SELECT * FROM medicines ORDER BY name";
        return jdbcTemplate.query(sql, medicineRowMapper);
    }

    public Medicine findById(Long id) {
        String sql = "SELECT * FROM medicines WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, medicineRowMapper, id);
    }

    public void save(Medicine medicine) {
        String sql = "INSERT INTO medicines (name, manufacturer, price, quantity, expiry_date, description) VALUES (?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql, medicine.getName(), medicine.getManufacturer(), 
            medicine.getPrice(), medicine.getQuantity(), medicine.getExpiryDate(), medicine.getDescription());
    }

    public void update(Medicine medicine) {
        String sql = "UPDATE medicines SET name = ?, manufacturer = ?, price = ?, quantity = ?, expiry_date = ?, description = ? WHERE id = ?";
        jdbcTemplate.update(sql, medicine.getName(), medicine.getManufacturer(), 
            medicine.getPrice(), medicine.getQuantity(), medicine.getExpiryDate(), medicine.getDescription(), medicine.getId());
    }

    public void deleteById(Long id) {
        String sql = "DELETE FROM medicines WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}