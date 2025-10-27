package webservice.repository;

import webservice.model.Drug;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class DrugRepository {

  private final JdbcTemplate jdbcTemplate;

  public DrugRepository(JdbcTemplate jdbcTemplate) {
    this.jdbcTemplate = jdbcTemplate;
  }

  // Mapper untuk hasil query ke objek Java
  private RowMapper<Drug> rowMapper = (rs, rowNum) -> {
    Drug drug = new Drug();
    drug.setDrugId(rs.getInt("drug_id"));
    drug.setDrugName(rs.getString("drug_name"));
    drug.setPrice(rs.getDouble("price"));
    drug.setStock(rs.getInt("stock"));
    return drug;
  };

  // Query ambil semua data
  public List<Drug> findAll() {
    String sql = "SELECT drug_id, drug_name, price, stock FROM drugs";
    return jdbcTemplate.query(sql, rowMapper);
  }

  // Query ambil data berdasarkan ID
  public Drug findById(int id) {
    String sql = "SELECT drug_id, drug_name, price, stock FROM drugs WHERE drug_id = ?";
    return jdbcTemplate.queryForObject(sql, rowMapper, id);
  }
}
