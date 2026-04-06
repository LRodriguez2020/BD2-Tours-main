package unlp.info.bd2.model;


import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jakarta.persistence.*;

@Entity
@Table(name = "tourguideusers")
@DiscriminatorValue("TourGuideUser")
public class TourGuideUser extends User {

    //

    @Column(name = "education", length = 32)
    private String education;

    @ManyToMany(cascade=CascadeType.MERGE, mappedBy="tourGuideList", fetch = FetchType.LAZY )
    private List<Route> routes;


    public String getEducation() {
        return education;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    public List<Route> getRoutes() {
        return routes;
    }

    public void setRoutes(List<Route> routes) {
        this.routes = routes;
    }

    public void addRoute(Route rout){
        this.routes.add(rout);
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

    public TourGuideUser(String username, String password, String fullName, String email, Date  birthdate,  String phoneNumber, String education){
        super( username,  password,  fullName,  email,   birthdate,   phoneNumber);
        this.routes = new ArrayList<Route>();
        this.education = education;
        
    }

    public TourGuideUser() {
    }

}
