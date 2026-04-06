package unlp.info.bd2.model;

import java.util.Date;
import java.util.List;
import java.util.ArrayList;
import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.*;

@Entity
@Table(name = "purchases")
public class Purchase {
    @Id    
    @Column(name = "purchase_id", nullable = false, unique = true)  
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(name = "code", nullable = false, length = 32, unique = true) 
    private String code;

    @Column(name = "totalPrice", nullable = false) 
    private float totalPrice;

    @Column(name = "date", nullable = false) 
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private Date date;
    
    @ManyToOne(fetch = FetchType.EAGER, cascade={CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.EAGER, cascade={CascadeType.PERSIST, CascadeType.MERGE}) 
    @JoinColumn(name = "route_id")
    private Route route;

    @OneToOne (fetch=FetchType.LAZY, cascade={CascadeType.REMOVE})  //dado que la review puede o no estar, se coloco lazy
    @JoinColumn(name = "review_id", referencedColumnName = "review_id")
    private Review review;
    
    @Column(name = "itemServiceList") 
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "purchase", cascade={CascadeType.REMOVE})
    private List<ItemService> itemServiceList;



    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public float getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(float totalPrice) {
        this.totalPrice = totalPrice;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Route getRoute() {
        return route;
    }

    public void setRoute(Route route) {
        this.route = route;
    }

    public Review getReview() {
        return review;
    }

    public void setReview(Review review) {
        this.review = review;
    }

    public List<ItemService> getItemServiceList() {
        return itemServiceList;
    }

    public void setItemServiceList(List<ItemService> itemServiceList) {
        this.itemServiceList = itemServiceList;
    }

    public void addReview(Review review){
        this.review=review;
    }
    
    public void addItemServiceList(ItemService its){
        this.itemServiceList.add(its);
        this.totalPrice=this.totalPrice+its.getQuantity()*its.getService().getPrice();
    }

    public Purchase(String code, Route route, User user){
        this.code=code;
        this.date = new Date();
        this.user=user;
        this.route=route;
        this.totalPrice=route.getPrice();
        this.itemServiceList = new ArrayList<ItemService>(); 
        user.addPurchase(this);  
    }
    public Purchase(String code, Date date, Route route, User user){
        this.code=code;
        this.date = date;
        this.user=user;
        this.route=route;
        this.totalPrice=route.getPrice();
        this.itemServiceList = new ArrayList<ItemService>();
        user.addPurchase(this);
    }

    public Purchase(){}
}
