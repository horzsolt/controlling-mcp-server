package com.gw.controlling_mcp_server;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;


public interface RevenueRepository extends CrudRepository<BigDecimal, Long> {

    @Query(
            value = """
            SELECT
                SUM(ARBEVETEL_NFT) AS ARBEVETEL
            FROM dbo.v_qad_arbevetel_union
            WHERE BIZONYLAT_DATUM >= :fromDate
              AND BIZONYLAT_DATUM <= :toDate
            """
    )
    BigDecimal getSumRevenueBetweenTwoDates(
            @Param("fromDate") LocalDate fromDate,
            @Param("toDate") LocalDate toDate
    );
}
