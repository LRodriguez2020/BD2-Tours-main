package unlp.info.bd2.model;

import jakarta.persistence.*;

@Entity
@Table(name = "itemservices")
public class ItemService {
    @Id
    @Column(name = "itemservice_id", nullable = false, unique = true)
    @GeneratedValue(strategy = GenerationType.IDENTITY)  
    Long id;

    @Column(name = "quantity", nullable = false)  
    private int quantity;

    @ManyToOne(fetch = FetchType.EAGER, cascade={CascadeType.PERSIST, CascadeType.MERGE}) //trae a la compra el buscar este itemservice especifico
    @JoinColumn(name = "purchases_id", referencedColumnName = "purchase_id")
    private Purchase purchase;
    
    @ManyToOne(fetch = FetchType.EAGER, cascade={CascadeType.PERSIST, CascadeType.MERGE}) //trae al servicio el buscar este itemservice especifico
    @JoinColumn(name = "services_id", referencedColumnName = "service_id")
    private Service service;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Purchase getPurchase() {
        return purchase;
    }

    public void setPurchase(Purchase purchase) {
        this.purchase = purchase;
    }

    public Service getService() {
        return service;
    }

    public void setService(Service service) {
        this.service = service;
    }

    public ItemService( int quantity, Purchase purchase, Service service){
        this.quantity=quantity;
        this.purchase=purchase;
        this.service=service;
    }

    public ItemService(){}
}
