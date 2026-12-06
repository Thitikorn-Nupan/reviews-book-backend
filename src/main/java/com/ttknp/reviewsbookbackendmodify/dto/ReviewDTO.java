package com.ttknp.reviewsbookbackendmodify.dto;

import com.ttknp.reviewsbookbackendmodify.entities.Book;
import com.ttknp.reviewsbookbackendmodify.entities.Review;
import com.ttknp.reviewsbookbackendmodify.entities.UserForSelect;
import com.ttknp.reviewsbookbackendmodify.exception.ContentNotAllowed;
import com.ttknp.reviewsbookbackendmodify.helpers.jdbc.ModelJdbcExecuteHelper;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.stereotype.Service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Service
public class ReviewDTO extends ModelJdbcExecuteHelper<Review> {

    @Override
    public List<Review> findAll() {
        return jdbcSelectExecute.selectAll(Review.class);
    }


    public List<Review> findAllIncludeRelation() {
        return jdbcSelectExecute.selectDynamicRelation(
                Review.class,
                Book.class,
                UserForSelect.class,
                "bid",
                "uid",
                new ReviewsJoinBookAndUserResultSetExtractor());
    }

    public List<Review> findAllIncludeRelationByUserId(Long uid) {
        return jdbcSelectExecute.selectDynamicRelation(
                Review.class,
                Book.class,
                UserForSelect.class,
                "bid",
                "uid",
                "uid",
                new ReviewsJoinBookAndUserResultSetExtractor(),
                uid);
    }


    @Override
    public <U> List<U> findAllOnlyColumn(String columnName) {
        return List.of();
    }

    @Override
    public <U> Review findOneIncludeRelation(U pk) {
        return null;
    }

    @Override
    public <U> Review findOneByPk(U pk) {
        return null;
    }

    @Override
    public Integer saveModel(Review model) {
        try {
            return jdbcUpdateExecute.insertOne(Review.class, model);
        } catch (Exception e) {
            throw new ContentNotAllowed(e);
        }
    }

    @Override
    public Integer editModelByPk(Review model) {
        int result = 0;
        try {
            result = jdbcSelectExecute.selectCount(Review.class, "rid", model.getRid());
            if (result > 0) { // Found = can edit
                result = jdbcUpdateExecute.updateOne(Review.class, model, "rid");
            }
            return result;
        }  catch (Exception e) {
            throw new ContentNotAllowed(e);
        }
    }

    @Override
    public <U> Integer removeModelByPk(U pk) {
        int result = 0;
        result = jdbcSelectExecute.selectCount(Review.class, "rid", pk);
        if (result > 0) { // Found = can remove
            result = jdbcUpdateExecute.deleteOne(Review.class, "rid", pk);
        }
        return result;
    }

    private static class ReviewsJoinBookAndUserResultSetExtractor implements ResultSetExtractor<List<Review>> {
        @Override
        public List<Review> extractData(ResultSet rs) throws SQLException {
            List<Review> reviewList = new ArrayList<>(); // Note set won't cut the duplicate object if you forget set Override equals() and hashCode() on your POJOs

            while (rs.next()) {

                Book book = new Book();
                book.setBid(rs.getLong("bid"));
                book.setTitle(rs.getString("title"));
                book.setDescription(rs.getString("description"));
                book.setImage(rs.getString("image"));
                book.setPrice(rs.getDouble("price"));
                book.setBtid(rs.getLong("btid"));

                UserForSelect user = new UserForSelect();
                user.setUsername(rs.getString("username"));
                user.setAuthorities(rs.getString("authorities"));
                user.setUid(rs.getLong("uid"));

                Review review = new Review();
                review.setRid(rs.getLong("rid"));
                review.setComment(rs.getString("comment"));
                review.setDatetime(rs.getInt("datetime"));
                review.setRating(rs.getFloat("rating"));

                review.setUid(rs.getLong("uid"));
                review.setBid(rs.getLong("bid"));
                review.setBook(book);
                review.setUser(user);

                reviewList.add(review);
            }


            return reviewList;
        }
    }
}
