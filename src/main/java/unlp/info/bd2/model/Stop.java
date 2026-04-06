package unlp.info.bd2.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "stops")
public class Stop {

    @Id
    @Column(name = "stop_id", nullable = false, unique = true) 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, unique = true, length = 64)
    private String name;

    @Column(name = "description", length = 256)
    private String description;

    @ManyToMany( cascade={CascadeType.MERGE}, mappedBy="stops", fetch = FetchType.LAZY)
    private List<Route> routes;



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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Stop(String name, String desc){
        this.name=name;
        this.description=desc;
        this.routes = new ArrayList<Route>();
    }

    public Stop(){}
}
