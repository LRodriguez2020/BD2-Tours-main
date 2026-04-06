package unlp.info.bd2.model;

import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;

@Entity
@Table(name = "routes")
public class Route {
    @Id
    @Column(name = "route_id", nullable = false, unique = true) 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", length = 32)
    private String name;

    @Column(name = "price", nullable = false)
    private float price;

    @Column(name = "totalkm", nullable = false)
    private float totalKm;

    @Column(name = "maxnumberusers", nullable = false)
    private int maxNumberUsers;
     
    @ManyToMany(fetch = FetchType.LAZY, cascade={CascadeType.PERSIST, CascadeType.MERGE})    
    @JoinTable(name = "routes_stops",
        joinColumns = @JoinColumn(name = "route_id"),
        inverseJoinColumns =@JoinColumn(name = "stop_id"))
    private List<Stop> stops;

    @ManyToMany(fetch = FetchType.LAZY, cascade={CascadeType.MERGE})       
    @JoinTable(name = "routes_driverusers",
        joinColumns = @JoinColumn(name = "route_id"),
        inverseJoinColumns =@JoinColumn(name = "driveruser_id"))
    private List<DriverUser> driverList;

    @ManyToMany(fetch = FetchType.LAZY, cascade={CascadeType.MERGE})       
    @JoinTable(name = "routes_tourguideusers",
        joinColumns = @JoinColumn(name = "route_id"),
        inverseJoinColumns =@JoinColumn(name = "tourguideuser_id"))
    private List<TourGuideUser> tourGuideList;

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

    public float getTotalKm() {
        return totalKm;
    }

    public void setTotalKm(float totalKm) {
        this.totalKm = totalKm;
    }

    public int getMaxNumberUsers() {
        return maxNumberUsers;
    }

    public void setMaxNumberUsers(int maxNumberUsers) {
        this.maxNumberUsers = maxNumberUsers;
    }

    public List<Stop> getStops() {
        return stops;
    }

    public void setStops(List<Stop> stops) {
        this.stops = stops;
    }

    public List<DriverUser> getDriverList() {
        return driverList;
    }

    public void setDriverList(List<DriverUser> driverList) {
        this.driverList = driverList;
    }

    public List<TourGuideUser> getTourGuideList() {
        return tourGuideList;
    }

    public void setTourGuideList(List<TourGuideUser> tourGuideList) {
        this.tourGuideList = tourGuideList;
    }

    public void addDriver(DriverUser driver){
        this.driverList.add(driver);
        driver.addRoute(this);
    }
    public void addTourGuide(TourGuideUser tour){
        this.tourGuideList.add(tour);
        tour.addRoute(this);
    }

    public Route(String name, float price, float totalKm, int maxNumberOfUsers, List<Stop> stops){
        this();
        this.name=name;
        this.price=price;
        this.totalKm=totalKm;
        this.maxNumberUsers=maxNumberOfUsers;
        this.stops=stops;
        this.driverList = new ArrayList<DriverUser>();
        this.tourGuideList = new ArrayList<TourGuideUser>();
    }

    public Route(){
        //this.driverList = new ArrayList<DriverUser>();
        //this.tourGuideList = new ArrayList<TourGuideUser>();
        //this.stops = new ArrayList<Stop>();
    }

}
