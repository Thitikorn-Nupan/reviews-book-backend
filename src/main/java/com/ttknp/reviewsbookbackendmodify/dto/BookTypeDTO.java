package com.ttknp.reviewsbookbackendmodify.dto;

import com.ttknp.reviewsbookbackendmodify.entities.BookType;
import com.ttknp.reviewsbookbackendmodify.helpers.jdbc.ModelJdbcExecuteHelper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookTypeDTO extends ModelJdbcExecuteHelper<BookType> {

    @Override
    public List<BookType> findAll() {
        return jdbcSelectExecute.selectAll(BookType.class);
    }

    @Override
    public <U> List<U> findAllOnlyColumn(String columnName) {
        return List.of();
    }

    @Override
    public <U> BookType findOneIncludeRelation(U pk) {
        return null;
    }

    @Override
    public <U> BookType findOneByPk(U pk) {
        return null;
    }

    @Override
    public Integer saveModel(BookType model) {
        return 0;
    }

    @Override
    public Integer editModelByPk(BookType model) {
        return 0;
    }

    @Override
    public <U> Integer removeModelByPk(U pk) {
        return 0;
    }
}
