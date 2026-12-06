package com.ttknp.reviewsbookbackendmodify.helpers.jdbc.select;

import com.ttknp.reviewsbookbackendmodify.helpers.generate_sql.SQLStatementService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JdbcSelectExecute {

    private static final Logger log = LoggerFactory.getLogger(JdbcSelectExecute.class);
    private final JdbcTemplate jdbcTemplate;
    private final SQLStatementService sqlStatementService;

    @Autowired
    public JdbcSelectExecute(JdbcTemplate jdbcTemplate, SQLStatementService sqlStatementService) {
        this.jdbcTemplate = jdbcTemplate;
        this.sqlStatementService = sqlStatementService;
    }

    private <U> List<U> executeQueryForList(String sql , Class<U> aTypeClass, Object... params) {
        return jdbcTemplate.queryForList(sql, aTypeClass,params);
    }

    private <T> List<T> executeQuery(String sql, RowMapper<T> rowMapper, Object... params) { // RowMapper as Mapping auto
        return jdbcTemplate.query(sql, rowMapper, params);
    }

    private <T> T executeQuery(String sql, ResultSetExtractor<T> resultSetExtractor, Object... params) { // RowMapper as Mapping auto
        return jdbcTemplate.query(sql, resultSetExtractor, params);
    }

    private <T> T executeQueryForObject(String sql, RowMapper<T> rowMapper, Object... params) {
        return jdbcTemplate.queryForObject(sql, rowMapper, params);
    }

    /** Note, Class<T> aClassType for specify return type */
    private <U> U executeQueryForObject(String sql, Class<U> aClassType, Object... params) {
        return jdbcTemplate.queryForObject(sql, aClassType, params);
    }

    // ------------ Select as List ------------
    public <T> List<T> selectAll(String sql,Class<T> aBeanClass) { // for custom sql
        return executeQuery(sql , new BeanPropertyRowMapper<>(aBeanClass) ,null);
    }

    public <T> List<T> selectAll(Class<T> aBeanClass) {
        StringBuilder sql = sqlStatementService.getSelectStartFrom(aBeanClass);
        // log.debug("sql = {}", sql);
        return executeQuery(sql.toString() , new BeanPropertyRowMapper<>(aBeanClass) ,null);
    }

    public <T> List<T> selectAllWhere(Class<T> aBeanClass,String uniqColumnName, Object param) {
        StringBuilder sql = sqlStatementService.getSelectStartFromWhere(aBeanClass, uniqColumnName);
        return executeQuery(sql.toString() , new BeanPropertyRowMapper<>(aBeanClass) ,param);
    }


    public <T> T selectOne(Class<T> aBeanClass,String uniqColumnName ,Object param) {
        StringBuilder sql = sqlStatementService.getSelectStartFromWhere(aBeanClass, uniqColumnName);
        return executeQueryForObject(sql.toString(), new BeanPropertyRowMapper<T>(aBeanClass), param);
    }


    // ------------ Select Count ------------
    public <T>  Integer selectCount( Class<T> aBeanClass , String uniqColumnName, Object param) {
        StringBuilder sql = sqlStatementService.getSelectCountFromWhere(aBeanClass, uniqColumnName);
        return executeQueryForObject(sql.toString(),Integer.class,param);
    }

    public <T> Integer selectCount( Class<T> aBeanClass ) {
        StringBuilder sql = sqlStatementService.getSelectCountFrom(aBeanClass);
        return executeQueryForObject(sql.toString(),Integer.class,null);
    }



    //  can't be T return type because sometimes i select as all or select as one

    public <V> V selectDynamicRelation(String sql, ResultSetExtractor<V> resultSetExtractor, Object param) {
        // log.debug("sql = {}", sql);
        return executeQuery(sql.toString(), resultSetExtractor, param);
    }

    public <V,T,S> V selectDynamicRelation(Class<T> aBeanClass, Class<S> aBean2Class, String uniqKeyBean2, ResultSetExtractor<V> resultSetExtractor, Object param) {
        StringBuilder sql = sqlStatementService.getSelectStartFromLeftJoinOnceWhere(aBeanClass,aBean2Class,uniqKeyBean2);
        log.debug("sql = {}", sql);
        return executeQuery(sql.toString(), resultSetExtractor, param);
    }

    public <V,T,S,U> V selectDynamicRelation(Class<T> aBeanClass, Class<S> aBean2Class,Class<U> aBean3Class, String uniqKeyBean2, String uniqKeyBean3,ResultSetExtractor<V> resultSetExtractor) {
        StringBuilder sql = sqlStatementService.getSelectStartFromJoinTwice(aBeanClass,aBean2Class,aBean3Class,uniqKeyBean2,uniqKeyBean3);
        return executeQuery(sql.toString(), resultSetExtractor, null);
    }

    public <V,T,S,U> V selectDynamicRelation(Class<T> aBeanClass, Class<S> aBean2Class,Class<U> aBean3Class, String uniqKeyBean2, String uniqKeyBean3,String uniqKeyWhere,ResultSetExtractor<V> resultSetExtractor,Object param) {
        StringBuilder sql = sqlStatementService.getSelectStartFromJoinTwiceWhere(aBeanClass,aBean2Class,aBean3Class,uniqKeyBean2,uniqKeyBean3,uniqKeyWhere);
        return executeQuery(sql.toString(), resultSetExtractor, param);
    }

}
