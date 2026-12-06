package com.ttknp.reviewsbookbackendmodify.helpers.jdbc.update;

import com.ttknp.reviewsbookbackendmodify.helpers.generate_sql.SQLStatementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class JdbcUpdateExecute {

    private final JdbcTemplate jdbcTemplate;
    private final SQLStatementService sqlStatementService;

    @Autowired
    public JdbcUpdateExecute(JdbcTemplate jdbcTemplate, SQLStatementService sqlStatementService) {
        this.jdbcTemplate = jdbcTemplate;
        this.sqlStatementService = sqlStatementService;
    }

    /** Note, update works for insert & delete & update statements */
    private Integer executeUpdate(String sql, Object... params) {
        return jdbcTemplate.update(sql, params);
    }

    // ------------ Dynamic insert statement auto map param ------------
    public <T> Integer insertOne(Class<T> aBeanClass, T aBeanObject) throws IllegalAccessException {
        List<Object> objectsValues = new ArrayList<>();
        StringBuilder sql = sqlStatementService.getInsertIntoAndMapValuesToList(aBeanClass, aBeanObject,objectsValues);
        return executeUpdate(sql.toString(),objectsValues.toArray());
    }


    // ------------ Dynamic update statement auto map param  ------------
    public <T> Integer updateOne(Class<T> aBeanClass, T aBeanObject,String uniqColumnName) throws IllegalAccessException {
        List<Object> objectsValues = new ArrayList<>();
        StringBuilder sql = sqlStatementService.getUpdateFromAndMapValuesToList(aBeanClass,aBeanObject,uniqColumnName,objectsValues);
        return executeUpdate(sql.toString(),objectsValues.toArray());
    }

    public <T> Integer deleteOne(Class<T> aBeanClass, String uniqColumnName,Object uniqValue)  {
        StringBuilder sql = sqlStatementService.getDeleteFromWhere(aBeanClass,uniqColumnName);
        return executeUpdate(sql.toString(),uniqValue);
    }


    /*

    // ------------ Dynamic delete statement ------------
    public Integer deleteOne(Class<T> aBeanClass, String uniqColumnName,Object uniqValue) throws IllegalAccessException {
        StringBuilder stringBuilderSQL = new StringBuilder()
                .append(SQLSyntaxService.DELETE)
                .append(jdbcCommonService.getSchemaAndTableNameOnTableAnnotation(aBeanClass))
                .append(" where ")
                .append(uniqColumnName+" ")
                .append(SQLSyntaxService.ASSIGN_EQUAL);
        log.debug("sql delete = {}", stringBuilderSQL.toString());
        return executeUpdate(stringBuilderSQL.toString(),uniqValue);
    }

    public Integer deleteOne(Class<T> aBeanClass, String uniqColumnName, String uniqSubColumnName,Object ...params) throws IllegalAccessException {
        StringBuilder stringBuilderSQL = new StringBuilder()
                .append(SQLSyntaxService.DELETE)
                .append(jdbcCommonService.getSchemaAndTableNameOnTableAnnotation(aBeanClass))
                .append(" where ")
                .append(uniqColumnName)
                .append(SQLSyntaxService.ASSIGN_EQUAL)
                .append(" and ")
                .append(uniqSubColumnName)
                .append(SQLSyntaxService.ASSIGN_EQUAL);
        log.debug("sql delete = {}", stringBuilderSQL.toString());
        return executeUpdate(stringBuilderSQL.toString(),params);
    }
*/

}
