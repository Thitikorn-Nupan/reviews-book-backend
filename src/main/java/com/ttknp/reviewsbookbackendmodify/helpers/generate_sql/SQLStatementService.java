package com.ttknp.reviewsbookbackendmodify.helpers.generate_sql;

import com.ttknp.reviewsbookbackendmodify.helpers.custom_annotations.IgnoreGenerateSQL;
import com.ttknp.reviewsbookbackendmodify.helpers.jdbc.useful_services.JdbcEntityService;
import com.ttknp.reviewsbookbackendmodify.helpers.jdbc.useful_services.SQLSyntaxService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;


@Component
public class SQLStatementService {

    private static final Logger log = LoggerFactory.getLogger(SQLStatementService.class);
    private final JdbcEntityService jdbcEntityService;

    @Autowired
    public SQLStatementService(JdbcEntityService jdbcEntityService) {
        this.jdbcEntityService = jdbcEntityService;
    }

    public <T> StringBuilder getSelectStartFrom(Class<T> aBeanClass) { // U can be only String , Integer , ... anything but should not be Object
        return new StringBuilder()
                .append(SQLSyntaxService.SELECT_START)
                .append(jdbcEntityService.getTableNameOnTableAnnotation(aBeanClass));
    }

    public <T> StringBuilder getSelectStartFromWhere(Class<T> aBeanClass, String uniqColumnName) {
        StringBuilder sql = getSelectStartFrom(aBeanClass)
                .append(" where ")
                .append(uniqColumnName)
                .append(SQLSyntaxService.ASSIGN_EQUAL);
        return sql;
    }

    public <T, S> StringBuilder getSelectStartFromJoinOnceWhere(Class<T> aBeanClass, Class<S> aBean2Class, String uniqKeyBean2) { // U can be only String , Integer , ... anything but should not be Object

        return new StringBuilder()
                .append(SQLSyntaxService.SELECT_START)
                .append(jdbcEntityService.getTableNameOnTableAnnotation(aBeanClass) + " b ")
                .append("join " + jdbcEntityService.getTableNameOnTableAnnotation(aBean2Class) + " b2 ")
                .append("on b." + uniqKeyBean2 + " = b2." + uniqKeyBean2 + " ")
                .append("where b." + uniqKeyBean2)
                .append(SQLSyntaxService.ASSIGN_EQUAL);
    }

    public <T, S> StringBuilder getSelectStartFromLeftJoinOnceWhere(Class<T> aBeanClass, Class<S> aBean2Class, String uniqKeyBean2) { // U can be only String , Integer , ... anything but should not be Object
        return new StringBuilder()
                .append(SQLSyntaxService.SELECT_START)
                .append(jdbcEntityService.getTableNameOnTableAnnotation(aBeanClass) + " b ")
                .append("left join " + jdbcEntityService.getTableNameOnTableAnnotation(aBean2Class) + " b2 ")
                .append("on b." + uniqKeyBean2 + " = b2." + uniqKeyBean2 + " ")
                .append("where b." + uniqKeyBean2)
                .append(SQLSyntaxService.ASSIGN_EQUAL);
    }

    public <T, S, U> StringBuilder getSelectStartFromJoinTwice(Class<T> aBeanClass, Class<S> aBean2Class, Class<U> aBean3Class, String uniqKeyBean2, String uniqKeyBean3) {
        return new StringBuilder()
                .append(SQLSyntaxService.SELECT_START)
                .append(jdbcEntityService.getTableNameOnTableAnnotation(aBeanClass) + " b ")
                .append("join " + jdbcEntityService.getTableNameOnTableAnnotation(aBean2Class) + " b2 ")
                .append("on b." + uniqKeyBean2 + " = b2." + uniqKeyBean2 + " ")
                .append("join " + jdbcEntityService.getTableNameOnTableAnnotation(aBean3Class) + " b3 ")
                .append("on b." + uniqKeyBean3 + " = b3." + uniqKeyBean3 + " ");
    }

    public <T, S, U> StringBuilder getSelectStartFromJoinTwiceWhere(Class<T> aBeanClass, Class<S> aBean2Class, Class<U> aBean3Class, String uniqKeyBean2, String uniqKeyBean3, String uniqKeyWhere) {
        StringBuilder sql = getSelectStartFromJoinTwice(aBeanClass, aBean2Class, aBean3Class, uniqKeyBean2, uniqKeyBean3)
                .append(" where ")
                .append(" b." + uniqKeyWhere)
                .append(SQLSyntaxService.ASSIGN_EQUAL);
        return sql;
    }


    public <T> StringBuilder getSelectCountFrom(Class<T> aBeanClass) {
        return new StringBuilder()
                .append(SQLSyntaxService.SELECT_COUNT)
                .append(jdbcEntityService.getTableNameOnTableAnnotation(aBeanClass));
    }

    public <T> StringBuilder getSelectCountFromWhere(Class<T> aBeanClass, String uniqColumnName) {
        StringBuilder sql = getSelectCountFrom(aBeanClass)
                .append(" where ")
                .append(uniqColumnName)
                .append(SQLSyntaxService.ASSIGN_EQUAL);
        return sql;
    }


    public <T> StringBuilder getInsertIntoAndMapValuesToList(Class<T> aBeanClass, T aBeanObject, List<Object> objectsValues) throws IllegalAccessException {
        StringBuilder stringBuilderSQL, stringBuilderSQLValues;

        stringBuilderSQL = new StringBuilder();
        stringBuilderSQLValues = new StringBuilder();

        stringBuilderSQL.append(SQLSyntaxService.INSERT);
        stringBuilderSQL.append(jdbcEntityService.getTableNameOnTableAnnotation(aBeanClass));
        stringBuilderSQL.append(" (");

        stringBuilderSQLValues.append(" values (");

        Field[] fields = aBeanClass.getDeclaredFields(); // get each props as array of class
        // objectsValues = new ArrayList<>(); initial outside

        for (int i = 0; i < fields.length; i++) {

            Field field = fields[i];

            if (!field.isAnnotationPresent(IgnoreGenerateSQL.class)) {

                // **** Make the field accessible if it's private
                field.setAccessible(true);
                Column columnAnnotation = null;
                String fieldName;
                Object fieldValue;

                if (field.isAnnotationPresent(Column.class)) {
                    columnAnnotation = field.getAnnotation(Column.class);
                }

                if (columnAnnotation != null) { // check if property name (POJO) it's not the same column name (Field Table)
                    fieldName = columnAnnotation.value();  // columnAnnotation => @org.springframework.data.relational.core.mapping.Column("full_name") columnAnnotation.value() =>  full_name
                } else {
                    fieldName = field.getName();
                }

                stringBuilderSQL
                        .append(fieldName)
                        .append(" ,");

                stringBuilderSQLValues
                        .append(SQLSyntaxService.ASSIGN)
                        .append(" ,");


                // **** Get the value of the field for the specific POJO instance
                fieldValue = field.get(aBeanObject);
                // log.debug("Field Name: {} , Value: {}" ,fieldName, fieldValue);
                objectsValues.add(fieldValue);
            }

        } // end for

        stringBuilderSQL
                .deleteCharAt(stringBuilderSQL.length() - 1)
                .append(")");

        stringBuilderSQLValues
                .deleteCharAt(stringBuilderSQLValues.length() - 1)
                .append(")");

        stringBuilderSQL
                .append(stringBuilderSQLValues);

        log.debug("sql insert = {}", stringBuilderSQL.toString());

        return stringBuilderSQL;
    }


    public <T> StringBuilder getUpdateFromAndMapValuesToList(Class<T> aBeanClass, T aBeanObject, String uniqColumnName, List<Object> objectsValues) throws IllegalAccessException {
        StringBuilder stringBuilderSQL  = new StringBuilder();

        stringBuilderSQL.append(SQLSyntaxService.UPDATE);
        stringBuilderSQL.append(jdbcEntityService.getTableNameOnTableAnnotation(aBeanClass));
        stringBuilderSQL.append(" set ");

        Field[] fields = aBeanClass.getDeclaredFields(); // get each props as array of class
        // List<Object> objectsValues = new ArrayList<>();

        for (Field field : fields) {

            if (!field.isAnnotationPresent(IgnoreGenerateSQL.class)) {

                field.setAccessible(true); // **** Make the field accessible if it's private
                Column columnAnnotation = null;
                String fieldName;
                Object fieldValue;

                if (field.isAnnotationPresent(Column.class)) {
                    columnAnnotation = field.getAnnotation(Column.class);
                }

                if (columnAnnotation != null) { // check if property name (POJO) it's not the same column name (Field Table)
                    fieldName = columnAnnotation.value();  // columnAnnotation => @org.springframework.data.relational.core.mapping.Column("full_name") columnAnnotation.value() =>  full_name
                } else {
                    fieldName = field.getName();
                }

                if (!uniqColumnName.equals(fieldName)) { // uniqColumnName.equals(fieldName) have to do on last element
                    stringBuilderSQL.append(fieldName)
                            .append(SQLSyntaxService.ASSIGN_EQUAL)
                            .append(" ,");

                    fieldValue = field.get(aBeanObject); // **** Get the value of the field for the specific POJO instance
                    log.debug("Field Name: {} , Value: {}", fieldName, fieldValue);
                    objectsValues.add(fieldValue);
                }
            }

        } // end for
        for (Field field : fields) {
            String fieldName;
            Column columnAnnotation = null;
            if (field.isAnnotationPresent(Column.class)) {
                columnAnnotation = field.getAnnotation(Column.class);
            }
            if (columnAnnotation != null) { // check if property name (POJO) it's not the same column name (Field Table)
                fieldName = columnAnnotation.value();  // columnAnnotation => @org.springframework.data.relational.core.mapping.Column("full_name") columnAnnotation.value() =>  full_name
            } else {
                fieldName = field.getName();
            }
            Object fieldValue;
            if (uniqColumnName.equals(fieldName)) {
                field.setAccessible(true); // **** Make the field accessible if it's private
                fieldValue = field.get(aBeanObject); // **** Get the value of the field for the specific POJO instance
                // log.debug("Field Name: {} , Value: {}", fieldName, fieldValue);
                objectsValues.add(fieldValue);
            }
        }

        stringBuilderSQL
                .deleteCharAt(stringBuilderSQL.length() - 1)
                .append(" where ")
                .append(uniqColumnName)
                .append(SQLSyntaxService.ASSIGN_EQUAL);

        return stringBuilderSQL;
    }


    public <T> StringBuilder getDeleteFromWhere(Class<T> aBeanClass, String uniqColumnName)  {
        StringBuilder sql = new StringBuilder()
                .append(SQLSyntaxService.DELETE)
                .append(jdbcEntityService.getTableNameOnTableAnnotation(aBeanClass))
                .append(" where ")
                .append(uniqColumnName)
                .append(SQLSyntaxService.ASSIGN_EQUAL);
        log.debug("sql delete = {}", sql.toString());
        return sql;
    }
}
