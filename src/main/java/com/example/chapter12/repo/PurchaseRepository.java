package com.example.chapter12.repo;

import com.example.chapter12.model.Purchase;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PurchaseRepository {

    private final JdbcTemplate jdbc;

    public PurchaseRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void store(Purchase purchase) {
        String sql = "INSERT INTO purchase VALUES (NULL, ?, ?)";
        jdbc.update(sql, purchase.getProduct(), purchase.getPrice());
    }

    public List<Purchase> findAll() {
        String sql = "SELECT * FROM purchase";

        RowMapper<Purchase> mapper = (rs, rowNum) -> {
            Purchase p = new Purchase();
            p.setId(rs.getInt("id"));
            p.setProduct(rs.getString("product"));
            p.setPrice(rs.getBigDecimal("price"));
            return p;
        };

        return jdbc.query(sql, mapper);
    }
}

