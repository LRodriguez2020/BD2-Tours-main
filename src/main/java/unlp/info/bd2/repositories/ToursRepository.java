package unlp.info.bd2.repositories;
import unlp.info.bd2.model.*;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.exception.ConstraintViolationException;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import unlp.info.bd2.utils.ToursException;

import java.util.List;
import java.util.Optional;
import java.util.Date;

@Repository
public class ToursRepository {

    @Autowired
    private SessionFactory sessionfactory;
    
    public Object repoPersist(Object objeto) throws ToursException{ //CREATE UPDATE
        Session session = this.sessionfactory.getCurrentSession();
        try {
            session.persist(objeto);       
            return objeto;
        }
        catch (ConstraintViolationException e) {
            throw  new ToursException("Constaint Violation");
        }
        catch (Exception e) {
            throw new ToursException(e.getMessage());
        }
    }

    public Object repoUpdate(Object objeto) throws ToursException {
        Session session = this.sessionfactory.getCurrentSession();
        try {
            session.merge(objeto);        
            return objeto;
        }
        catch (ConstraintViolationException e) {
            throw  new ToursException("No pudo realizarse la asignación");
        }
        catch (Exception e) {
            throw new ToursException(e.getMessage());
        }
    }

    public void repoDelete(Object objeto) throws ToursException{// DELETE
        Session session = this.sessionfactory.getCurrentSession();
        try {
            session.remove(objeto); 
        }
        catch (ConstraintViolationException e) {
            throw  new ToursException("Constaint Violation");
        }
        catch (Exception e) {
            throw new ToursException(e.getMessage());
        }
    }

    public  <T> Object repoGetById(Class<T> c, long id) {
        Session session = this.sessionfactory.getCurrentSession();
        Object result = session.get(c, id);    
        return result;
    }

    public Optional<User> getUserByUsername(String username) {
        try{
            Session session = this.sessionfactory.getCurrentSession();
            String queryString = "from User u where u.username = :username";
            TypedQuery<User> query = session.createQuery(queryString, User.class);
            query.setParameter("username", username);
            return query.getResultList().stream().findFirst();
        } catch (NoResultException ex) {
            return Optional.empty();
        }
    }

    public Optional<DriverUser> getDriverByUsername(String username) {
        try{
            Session session = this.sessionfactory.getCurrentSession();
            String queryString = "from DriverUser where username like :username";
            TypedQuery<DriverUser> query = session.createQuery(queryString, DriverUser.class);
            query.setParameter("username", username);
            return query.getResultList().stream().findFirst();
        } 
        catch (NoResultException ex) {
            throw ex;
        }
    }

    public Optional<TourGuideUser> getTourGuideByUsername(String username) {
        try{
            Session session = this.sessionfactory.getCurrentSession();
            String queryString = "from TourGuideUser where username like :username";
            TypedQuery<TourGuideUser> query = session.createQuery(queryString, TourGuideUser.class);
            query.setParameter("username", username);
            return query.getResultList().stream().findFirst();
        } 
        catch (NoResultException ex) {
            throw ex;
        }
    }

    public Optional<TourGuideUser> getTourGuideUserByUsername(String username) {
        try{
            Session session = this.sessionfactory.getCurrentSession();
            String queryString = "from TourGuideUser where username like :username";
            TypedQuery<TourGuideUser> query = session.createQuery(queryString, TourGuideUser.class);
            query.setParameter("username", username);
            return Optional.ofNullable(query.getSingleResult());
        } 
        catch (NoResultException ex) {
            throw ex;
        }
    }

    public Optional<Purchase> getPurchaseByCode(String pcode){        
        Session session = this.sessionfactory.getCurrentSession();           
        String queryString = "from Purchase where code like :pcode ";
        TypedQuery<Purchase> query = session.createQuery(queryString, Purchase.class);
        query.setParameter("pcode",pcode);  
        return query.getResultList().stream().findFirst();        
    }

    public Optional<Supplier> getSupplierById(Long id) {
        try{
            Session session = this.sessionfactory.getCurrentSession();
            String queryString = "from Supplier s where s.id = :id";
            TypedQuery<Supplier> query = session.createQuery(queryString, Supplier.class);
            query.setParameter("id", id);
            return Optional.ofNullable(query.getSingleResult());
        } catch (NoResultException ex) {
            return Optional.empty();
        }
    }

    public Optional<Supplier> getSupplierByAuthorizationNumber(String authorizationNumber) {
        try{
            Session session = this.sessionfactory.getCurrentSession();
            String queryString = "from Supplier s where s.authorizationNumber like :authorizationNumber";
            TypedQuery<Supplier> query = session.createQuery(queryString, Supplier.class);
            query.setParameter("authorizationNumber", authorizationNumber);
            return Optional.ofNullable(query.getSingleResult());
        } catch (NoResultException ex) {
            return Optional.empty();
        }
    }
    
    public List<Purchase> getAllPurchasesOfUsername(String username) {
        try{
            Session session = this.sessionfactory.getCurrentSession();
            //String queryString = "SELECT u FROM User u LEFT JOIN FETCH u.purchaseList WHERE u.username = :username";
            String queryString = "from Purchase p left join p.user u where u.username like :username";
            TypedQuery<Purchase> query = session.createQuery(queryString, Purchase.class);
            query.setParameter("username", username);

            return query.getResultList();
        }
        catch (NoResultException ex) {
            throw ex;
        }
    }

    public List<User> getUserSpendingMoreThan(float mount){
        try{
            Session session = this.sessionfactory.getCurrentSession();
            String queryString = "from User u join u.purchaseList up where up.totalPrice >= :mount";
            TypedQuery<User> query = session.createQuery(queryString, User.class);
            query.setParameter("mount", mount);            
            return query.getResultList();
        }
        catch (NoResultException ex) {
            throw ex;
        }
    }

    public long getCountOfPurchasesBetweenDates(Date start, Date end){
        long retorno = 0;
        try{
            Session session = this.sessionfactory.getCurrentSession();
            String queryString = "from Purchase p where p.date >= :start and p.date <= :end";
            TypedQuery<Purchase> query = session.createQuery(queryString, Purchase.class);
            query.setParameter("start", start);   
            query.setParameter("end", end);            
            retorno = query.getResultList().size();
            return retorno;
        }
        catch (NoResultException ex) {
            throw ex;
        }
    }   

    public long getMaxStopOfRoutes(){
        try{
            Session session = this.sessionfactory.getCurrentSession();
            String queryString = "select max(size(r.stops))from Route r";
            TypedQuery<Integer> query = session.createQuery(queryString, Integer.class);
            Integer maxStops = (Integer) query.getSingleResult();
            return  maxStops.longValue();          
        }  
        catch (NoResultException ex) {
            throw ex;
        }          
    }   

    public List<Stop> getStopByNameStart(String name){
        try{
            Session session = this.sessionfactory.getCurrentSession();
            String queryString = "from Stop u where u.name like concat(:stopname,'%')";            
            TypedQuery<Stop> query = session.createQuery(queryString, Stop.class);
            query.setParameter("stopname", name);
            return query.getResultList();
        }
        catch (NoResultException ex) {
            throw ex;
        }
    }


    public List<Route> getRoutesWithStop(Stop stop){   
        try{
            Session session = this.sessionfactory.getCurrentSession();
            String queryString = "from Route r join r.stops s where s.id = :sID";  
            TypedQuery<Route> query = session.createQuery(queryString, Route.class);                                   
            query.setParameter("sID", stop.getId());
            System.out.println(stop.getId()); 
            return query.getResultList();
        }   
        catch (NoResultException ex) {
            throw ex;
        }         
    }

    public List<Supplier> getTopNSuppliersInPurchases(int n){     
        try{
            Session session = this.sessionfactory.getCurrentSession();
            String queryString = "from Supplier sup join sup.services serv join serv.itemServiceList itp " +
            "join itp.purchase p group by (sup.id) order by count(p) desc";
            TypedQuery<Supplier> query = session.createQuery(queryString, Supplier.class);
            query.setMaxResults(n);

        return query.getResultList();
        }  
        catch (NoResultException ex) {
            throw ex;
        }          

    }

    public List<Purchase> getTop10MoreExpensivePurchasesInServices(){     
        try{
            Session session = this.sessionfactory.getCurrentSession();
            String queryString = "from Purchase p " +
                                 "where size(p.itemServiceList)>0 " +
                                 "order by p.totalPrice desc";
            TypedQuery<Purchase> query = session.createQuery(queryString, Purchase.class);
            query.setMaxResults(10);

            return query.getResultList();
        } 
        catch (NoResultException ex) {
            throw ex;
        }           

    }

    public List<User> getTop5UsersMorePurchases() {
        // from user join user.purchases 
        // from user order by size(user.purcharses) desc
        try{
            Session session = this.sessionfactory.getCurrentSession();
            String queryString = "from User u " +
                     "order by size(u.purchaseList) desc";
            TypedQuery<User> query = session.createQuery(queryString, User.class);
            query.setMaxResults(5);

            return query.getResultList();
        }
        catch (NoResultException ex) {
            throw ex;
        }
    }


    public List<Route> getRoutsNotSell() {
        try{
            Session session = this.sessionfactory.getCurrentSession();
            String queryString = "from Route r " +
                                 "where not exists (" +
                                 " from Purchase p " +
                                 "    where p.route = r" +
                                 ")";

            TypedQuery<Route> query = session.createQuery(queryString, Route.class);
            return query.getResultList();
        }
        catch (NoResultException ex) {
            throw ex;
        }
    }

    public List<Route> getTop3RoutesWithMaxRating() {
        try{
            Session session = this.sessionfactory.getCurrentSession();
            String queryString = "from Route r " +
                                "left join Purchase p with p.route = r "+
                                "join p.review re "+
                                "group by r "+
                                "order by avg(re.rating) desc";
            TypedQuery<Route> query = session.createQuery(queryString, Route.class);
            query.setMaxResults(3);

            return query.getResultList();
        }
        catch (NoResultException ex) {
            throw ex;
        }
    }

    public Service getMostDemandedService() {
        try{
            Session session = this.sessionfactory.getCurrentSession();
            String queryString = "from Service s " +
                                 "left join s.itemServiceList i " + 
                                 "group by s order by sum(i.quantity) desc";
            TypedQuery<Service> query = session.createQuery(queryString, Service.class);
            query.setMaxResults(1);
            return query.getSingleResult();
        } catch (NoResultException ex) {
            throw ex;
        }
    }

    public List<Service> getServiceNoAddedToPurchases() {
        try{
            Session session = this.sessionfactory.getCurrentSession();
            String queryString = "from Service s " +
                                 "where s.id not in (select service.id from ItemService) ";
            TypedQuery<Service> query = session.createQuery(queryString, Service.class);
            return query.getResultList();
        } catch (NoResultException ex) {
            throw ex;
        }
    }

    public List<TourGuideUser> getTourGuidesWithRating1() {
        try{
            Session session = this.sessionfactory.getCurrentSession();
            String queryString = "from TourGuideUser tg "
            + "join tg.routes r "
            + "join Purchase p on r.id = p.route.id "
            + "join p.review purchaseReview "
            + "where purchaseReview.rating = 1";
    
            TypedQuery<TourGuideUser> query = session.createQuery(queryString, TourGuideUser.class);
            return query.getResultList();
        } catch (NoResultException ex) {
            throw ex;
        }
    }

    public Optional<Service> getServiceByNameAndSupplierId(String name, Long id) throws ToursException{
        try{
            Session session = this.sessionfactory.getCurrentSession();
            String queryString = "from Service se join se.supplier su where se.name like :name AND su.id = :id ";
            TypedQuery<Service> query = session.createQuery(queryString, Service.class);                                            
            query.setParameter("name", name);                                            
            query.setParameter("id", id);
            return query.getResultList().stream().findFirst();
        } catch (NoResultException ex) {
            throw new ToursException("No se encuentra el servicio nombrado para el proveedor dado");
        }

    }

    public Long getNPurchaseOfRoute(Route route) throws ToursException{
        try{
            Session session = this.sessionfactory.getCurrentSession();            
            String queryString = "select count(p) from Purchase p join p.route r where r.id = :rid";
            TypedQuery<Long> query = session.createQuery(queryString, Long.class);                                            
            query.setParameter("rid", route.getId());   
            return query.getResultList().get(0);
        } catch (NoResultException ex) {
            throw new ToursException(ex.getMessage());
        }

    }

    public List<Route> getRoutesBelowPrice(float price) {
        try{
            Session session = this.sessionfactory.getCurrentSession();
            String queryString = "from Route r " +
                                 "where r.price < :price";
            TypedQuery<Route> query = session.createQuery(queryString, Route.class);                                            
            query.setParameter("price", price);
            return query.getResultList();
        } catch (NoResultException ex) {
            throw ex;
        }
    }

    public ToursRepository(){}
}
