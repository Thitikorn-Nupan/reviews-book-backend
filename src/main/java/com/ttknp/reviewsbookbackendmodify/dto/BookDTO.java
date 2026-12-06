package com.ttknp.reviewsbookbackendmodify.dto;

import com.ttknp.reviewsbookbackendmodify.entities.Book;
import com.ttknp.reviewsbookbackendmodify.entities.Review;
import com.ttknp.reviewsbookbackendmodify.exception.ContentNotAllowed;
import com.ttknp.reviewsbookbackendmodify.helpers.jdbc.ModelJdbcExecuteHelper;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.stereotype.Service;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Service
public class BookDTO extends ModelJdbcExecuteHelper<Book> {

    @Override
    public List<Book> findAll() {
        return jdbcSelectExecute.selectAll(Book.class);
    }

    public List<Book> findAllByType(Long btid) {
        return jdbcSelectExecute.selectAllWhere(Book.class,"btid",btid);
    }

    public List<Book> findAllByTypeCountReviews(Long btid) {
        StringBuilder sql = new StringBuilder()
                .append("SELECT b.* , COUNT(r.bid) AS totalReviews ")
                .append("FROM books b ")
                .append("LEFT JOIN reviews r ") // use left join because i still need totalReviews if it's 0
                .append("ON b.bid = r.bid ")
                .append("WHERE b.btid = ? ")
                .append("GROUP BY b.bid ");
        return jdbcSelectExecute.selectDynamicRelation(sql.toString(),new BooksJoinTotalReviewsResultSetExtractor(),btid);
    }

    public List<Book> findAllCountReviews() {
        StringBuilder sql = new StringBuilder()
                .append("SELECT b.* , COUNT(r.bid) AS totalReviews ")
                .append("FROM books b ")
                .append("JOIN reviews r ")
                .append("ON b.bid = r.bid ")
                .append("GROUP BY b.bid ");
        return jdbcSelectExecute.selectAll(sql.toString(),Book.class);
    }


    @Override
    public <U> List<U> findAllOnlyColumn(String columnName) {
        return List.of();
    }

    @Override
    public <U> Book findOneIncludeRelation(U pk) {
        return jdbcSelectExecute.selectDynamicRelation(Book.class, Review.class,"bid",new BookJoinReviewsResultSetExtractor(),pk);
    }

    @Override
    public <U> Book findOneByPk(U pk) {
        return null;
    }

    @Override
    public Integer saveModel(Book model) {
        try {
            return jdbcUpdateExecute.insertOne(Book.class,model);
        } catch (Exception exception) {
            // throw new RuntimeException(e);
            throw new ContentNotAllowed(exception);
        }
    }

    @Override
    public Integer editModelByPk(Book model) {
        try {
            return jdbcUpdateExecute.updateOne(Book.class,model,"bid");
        } catch (Exception exception) {
            throw new ContentNotAllowed(exception);
        }
    }

    @Override
    public <U> Integer removeModelByPk(U pk) {
        try {
            if (jdbcSelectExecute.selectCount(Review.class,"bid",pk) > 0) { // check relations
                jdbcUpdateExecute.deleteOne(Review.class,"bid",pk); // remove relations
            }
            return jdbcUpdateExecute.deleteOne(Book.class,"bid",pk); // remove main
        } catch (Exception exception) {
            throw new ContentNotAllowed(exception);
        }
    }

    private static class BookJoinReviewsResultSetExtractor implements ResultSetExtractor<Book> {
        @Override
        public Book extractData(ResultSet rs) throws SQLException {
            Book book = new Book();
            List<Review> reviewList = new ArrayList<>(); // Note set won't cut the duplicate object if you forget set Override equals() and hashCode() on your POJOs

            while (rs.next()) {

                book.setBid(rs.getLong("bid"));
                book.setTitle(rs.getString("title"));
                book.setDescription(rs.getString("description"));
                book.setImage(rs.getString("image"));
                book.setPrice(rs.getDouble("price"));
                book.setBtid(rs.getLong("btid"));


                if (rs.getLong("rid") > 0) {
                    Review review = new Review();
                    review.setRid(rs.getLong("rid"));
                    review.setComment(rs.getString("comment"));
                    review.setDatetime(rs.getInt("datetime"));
                    review.setRating(rs.getFloat("rating"));
                    reviewList.add(review);
                }

            }

            book.setTotalReviews(reviewList.size());
            book.setReviews(reviewList);
            return book;
        }
    }

    private static class BooksJoinTotalReviewsResultSetExtractor implements ResultSetExtractor<List<Book>> {

        @Override
        public List<Book> extractData(ResultSet rs) throws SQLException {
            List<Book> bookList = new ArrayList<>(); // Note set won't cut the duplicate object if you forget set Override equals() and hashCode() on your POJOs
            while (rs.next()) {
                Book book = new Book();
                book.setBid(rs.getLong("bid"));
                book.setTitle(rs.getString("title"));
                book.setDescription(rs.getString("description"));
                book.setImage(rs.getString("image"));
                book.setPrice(rs.getDouble("price"));
                book.setBtid(rs.getLong("btid"));
                book.setTotalReviews(rs.getInt("totalReviews"));

                bookList.add(book);
            }

            return bookList;
        }
    }


}
