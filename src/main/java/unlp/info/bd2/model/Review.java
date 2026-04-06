package unlp.info.bd2.model;
import jakarta.persistence.*;

@Entity
@Table(name = "reviews")
public class Review {

    @Id
    @Column(name = "review_id", nullable = false, unique = true)  
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "rating", nullable = false)
    private int rating;

    @Column(name = "comment", nullable = false, length = 96)
    private String comment;

    @OneToOne(fetch = FetchType.EAGER, mappedBy = "review", cascade={CascadeType.MERGE, CascadeType.PERSIST})
    private Purchase purchase;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public Purchase getPurchase() {
        return purchase;
    }

    public void setPurchase(Purchase purchase) {
        this.purchase = purchase;
    }

    public Review(int rating, String comment, Purchase purchase){
        this.rating=rating;
        this.comment=comment;
        this.purchase=purchase;
        purchase.addReview(this);
    }

    public Review(){}
}
