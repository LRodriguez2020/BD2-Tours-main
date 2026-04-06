package unlp.info.bd2.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "services")
public class Service {
    @Id
    @Column(name = "service_id", nullable = false, unique = true) 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", length = 32)
    private String name;

    @Column(name = "price")
    private float price;

    @Column(name = "description", length = 64)
    private String description;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "service", cascade={CascadeType.REMOVE})
    private List<ItemService> itemServiceList;

    @ManyToOne(fetch = FetchType.EAGER, cascade={CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "supplier_id")
    private Supplier supplier;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<ItemService> getItemServiceList() {
        return itemServiceList;
    }

    public void setItemServiceList(List<ItemService> itemServiceList) {
        this.itemServiceList = itemServiceList;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public void addItemServiceList(ItemService a){
        this.itemServiceList.add(a);
    }

    public Service(String name, float price, String description, Supplier supplier){
        this.name=name;
        this.price=price;
        this.description=description;
        this.supplier=supplier;
        this.itemServiceList = new ArrayList<ItemService>();
        supplier.addService(this);
    }

    public Service(){}
}
