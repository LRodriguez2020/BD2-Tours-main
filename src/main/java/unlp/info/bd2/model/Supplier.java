package unlp.info.bd2.model;

import java.util.List;
import java.util.ArrayList;

import jakarta.persistence.*;
@Entity
@Table(name = "supliers")
public class Supplier {
    @Id
    @Column(name = "supplier_id", nullable = false, unique = true) 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "businessName", length = 32)
    private String businessName;

    @Column(name = "authorizationNumber", length = 32, unique = true)
    private String authorizationNumber;

    @OneToMany (cascade={CascadeType.REMOVE, CascadeType.MERGE}, fetch = FetchType.LAZY, mappedBy = "supplier")
    private List<Service> services;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBusinessName() {
        return businessName;
    }

    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }

    public String getAuthorizationNumber() {
        return authorizationNumber;
    }

    public void setAuthorizationNumber(String authorizationNumber) {
        this.authorizationNumber = authorizationNumber;
    }

    public List<Service> getServices() {
        return services;
    }

    public void setServices(List<Service> services) {
        this.services = services;
    }

    public void addService(Service serv){
        this.services.add(serv);
    }

    public Supplier(String businessName, String authorizationNumber){
        this.businessName=businessName;
        this.authorizationNumber=authorizationNumber;
        this.services = new ArrayList<Service>();
    }


    public Supplier(){}

}
