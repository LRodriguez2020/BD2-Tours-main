package unlp.info.bd2.model;


import java.util.Date;
import java.util.List;
import java.util.ArrayList;


import jakarta.persistence.*;

@Entity
@Table(name = "driverusers")
@DiscriminatorValue("DriverUser")
public class DriverUser extends User {

    //

    @Column(name = "expedient", nullable = false, length = 32)  
    private String expedient;

    @ManyToMany(cascade={CascadeType.MERGE}, mappedBy="driverList", fetch = FetchType.LAZY)
    private List<Route> routes;

    public String getExpedient() {
        return expedient;
    }

    public void setExpedient(String expedient) {
        this.expedient = expedient;
    }

    public List<Route> getRoutes() {
        return routes;
    }

    public void setRouts(List<Route> routs) {
        this.routes = routs;
    }

    public void addRoute(Route rout){
        this.routes.add(rout);
    }

    public Long getId(){
        return super.getId();
    }

    public boolean haveResponsabilities(){
        boolean retorno = false;
        if(super.haveResponsabilities()){
            retorno = true;
        }
        if(!this.routes.isEmpty()){
            retorno = true;
        }
        return retorno;
    }

    public DriverUser(String username, String password, String fullName, String email, Date  birthdate,  String phoneNumber, String expedient){
        super( username,  password,  fullName,  email,   birthdate,   phoneNumber);
        this.routes = new ArrayList<Route>();
        this.expedient = expedient;
        
    }

    public DriverUser() {
    }
}
