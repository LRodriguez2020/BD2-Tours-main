package unlp.info.bd2.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import jakarta.persistence.*;

@Entity
@Table(name = "users")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name="user_type", 
  discriminatorType = DiscriminatorType.STRING)
public class User {
    @Id
    @Column(name = "user_id", nullable = false)  
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "username", nullable = false, length = 32, unique = true, updatable = false)  
    private String username;
    
    @Column(name = "password", nullable = false, length=32)
    private String password;

    @Column(name = "name", length = 32)
    private String name;

    @Column(name = "email", length = 64)
    private String email;

    @Column(name = "birthdate")
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private Date birthdate;
    
    @Column(name = "phoneNumber", length = 32)
    private String phoneNumber;
    
    @Column(name = "active", nullable = false)
    private boolean active;    
    
    @Column(name = "purchaseList")
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "user", cascade={CascadeType.REMOVE, CascadeType.MERGE})    
    private List<Purchase> purchaseList;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Date getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(Date birthdate) {
        this.birthdate = birthdate;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public List<Purchase> getPurchaseList() {
        return purchaseList;
    }

    public void setPurchaseList(List<Purchase> purchaseList) {
        this.purchaseList = purchaseList;
    }

    public void addPurchase(Purchase pur) {
        this.purchaseList.add(pur);
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean havePurchases(){
        if(this.purchaseList.isEmpty()){
            return false;
        }
        else{
            return true;
        }
    }

    public boolean haveResponsabilities(){
        return false;
    }


    public User(String username,  String password,  String fullName,  String email,  Date birthdate,  String phoneNumber){
        this.username=username;
        this.password=password;
        this.name=fullName;
        this.email=email;
        this.purchaseList = new ArrayList<Purchase>();
        this.birthdate=birthdate;
        this.phoneNumber=phoneNumber;
        this.active=true;
    }

    public User(){}
}
