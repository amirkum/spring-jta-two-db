package ru.vodokanal07.metersupload.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.vodokanal07.metersupload.mapper.MeterRowMapper;
import ru.vodokanal07.metersupload.model.Meter;

import java.util.List;
import java.util.Map;

@Service
public class MeterServiceImpl implements MeterService {
    private final NamedParameterJdbcTemplate mysqlJdbcTemplate;
    private final NamedParameterJdbcTemplate mssqlJdbcTemplate;

    public MeterServiceImpl(
            @Qualifier("mysqlJdbcTemplate") NamedParameterJdbcTemplate mysqlJdbcTemplate,
            @Qualifier("mssqlJdbcTemplate") NamedParameterJdbcTemplate mssqlJdbcTemplate
    ) {
        this.mysqlJdbcTemplate = mysqlJdbcTemplate;
        this.mssqlJdbcTemplate = mssqlJdbcTemplate;
    }

    /**
     * <a href="https://www.ibm.com/docs/en/baw/24.0.x?topic=ccssd-configuring-xa-transactions">Configuring XA transactions in MS SQL Server</a>
     * @throws Exception
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void process() throws Exception {
        String sql = "SELECT * FROM get_meters_details_values WHERE date_value < CURDATE()";
        List<Meter> meters = mysqlJdbcTemplate.query(sql, new MeterRowMapper());

        if (!meters.isEmpty()) {
            List<Long> ids = meters.stream().map(Meter::id).toList();
            mysqlJdbcTemplate.update("UPDATE meters_details SET status = 1 WHERE id IN (:ids)", new MapSqlParameterSource("ids", ids));
            mssqlJdbcTemplate.update("INSERT INTO Ads([Name],[PreviewContentName],[FullContentName]) VALUES(:id1, :id2, :id3)",
                    new MapSqlParameterSource(Map.of("id1", "1", "id2", "2", "id3", "3")));
            throw new Exception();
        }
    }
}
