package ru.vodokanal07.metersupload.mapper;

import org.springframework.jdbc.core.RowMapper;
import ru.vodokanal07.metersupload.model.Meter;

import java.sql.ResultSet;
import java.sql.SQLException;

public class MeterRowMapper implements RowMapper<Meter> {
    @Override
    public Meter mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new Meter(
                rs.getLong("id"),
                rs.getInt("terminal_id"),
                rs.getString("account_number"),
                rs.getString("period"),
                rs.getString("service_id"),
                rs.getString("service_name"),
                rs.getString("meter_id"),
                rs.getString("meter_name"),
                rs.getInt("start_value"),
                rs.getInt("current_value"),
                rs.getString("date_value")
        );
    }
}
