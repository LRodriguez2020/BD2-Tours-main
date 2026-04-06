
package unlp.info.bd2.services;
import unlp.info.bd2.model.*;
import unlp.info.bd2.repositories.*;
import java.util.Date;
import unlp.info.bd2.utils.ToursException;
import java.util.Optional;

import org.hibernate.exception.ConstraintViolationException;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.ArrayList;

// poner las anotaciones transaccionales con el modificador que corresponda 
// hacer todas las query en hql
// tirar las excepciones aca en particular que correspondan a la logica de implementacion
// revisar los mapeos, explicitar TODO> fetch type, cascadas necesarias, mapeos reversos, etc.
// revisar los test para agregar los throw con las excepcioens que corresponden a la logica
public class ToursServiceImpl implements ToursService{
    private ToursRepository myRepository;

    @Transactional
    public User createUser(String username, String password, String fullName, String email, Date birthdate, String phoneNumber) throws ToursException{
        User newuser = new User( username,  password,  fullName,  email,  birthdate,  phoneNumber);     
        return (User)myRepository.repoPersist(newuser);
    }

    @Transactional
    public DriverUser createDriverUser(String username, String password, String fullName, String email, Date birthdate, String phoneNumber, String expedient) throws ToursException{
        DriverUser newuser = new DriverUser( username,  password,  fullName,  email,  birthdate,  phoneNumber, expedient); 
        return (DriverUser)myRepository.repoPersist(newuser);
    }

    @Transactional
    public TourGuideUser createTourGuideUser(String username, String password, String fullName, String email, Date birthdate, String phoneNumber, String education) throws ToursException{
        TourGuideUser newuser = new TourGuideUser( username,  password,  fullName,  email,  birthdate,  phoneNumber, education);  
        return (TourGuideUser)myRepository.repoPersist(newuser);
    }

    @Transactional(readOnly = true)
    public Optional<User> getUserById(Long id) throws ToursException{
        try {
            Optional<User> oUser= Optional.of((User)this.myRepository.repoGetById(User.class,id));
            return oUser;
        }
        catch(NullPointerException e){
            throw new ToursException("No se pudo obtener el usuario");
        }
        catch (Exception e) {
            throw new ToursException("No se pudo obtener el usuario");
        }
    }

    @Transactional(readOnly = true)
    public Optional<User> getUserByUsername(String username) throws ToursException{
        try{
            return this.myRepository.getUserByUsername(username);
        }
        catch(NullPointerException e){
            throw new ToursException("No se pudo obtener el usuario");
        }
        catch (Exception e) {
            throw new ToursException("No se pudo obtener el usuario");
        }
    }

    @Transactional()
    public User updateUser(User user) throws ToursException{
        try{
            Optional<User> useronDB = this.myRepository.getUserByUsername(user.getUsername()); 
            if(useronDB.isPresent()){              
                if(!(useronDB.get().getId()==user.getId()) && useronDB.get().getUsername()==user.getUsername()){
                    throw new ToursException("Nombre de usuario en uso");
                }
                else{
                    return (User)this.myRepository.repoUpdate(user);
                }
            }
            else{
                return user;
            } 
        }
        catch(NullPointerException e){
            throw new ToursException("No existe el usuario a actualizar");
        }
           
    }

    @Transactional()
    public void deleteUser(User user) throws ToursException{
        if(user.isActive()){
            if(!user.haveResponsabilities()){
                if(!user.havePurchases()){
                    this.myRepository.repoDelete(user);
                }
                else{
                    user.setActive(false);     
                }
            }
            else{
                throw new ToursException("El usuario no puede ser desactivado");
            }
        }
        else{
            throw new ToursException("El usuario se encuentra desactivado");
        }     
    }

    @Transactional() 
    public Stop createStop(String name, String description) throws ToursException{
        Stop st = new Stop(name, description);
        return (Stop)this.myRepository.repoPersist(st);
    }

    public List<Stop> getStopByNameStart(String name){
        List<Stop> ret = new ArrayList<Stop>();
        ret = this.myRepository.getStopByNameStart(name);
        return ret;
    }

    @Transactional()
    public Route createRoute(String name, float price, float totalKm, int maxNumberOfUsers, List<Stop> stops) throws ToursException{
        Route newroute = new Route(name, price , totalKm, maxNumberOfUsers, stops);
        return (Route)this.myRepository.repoPersist(newroute);
    }

    @Transactional(readOnly = true)
    public Optional<Route> getRouteById(Long id){
        return Optional.of((Route)this.myRepository.repoGetById(Route.class, id));
    }

    @Transactional(readOnly = true)
    public List<Route> getRoutesBelowPrice(float price) {
        return myRepository.getRoutesBelowPrice(price);
    }

    @Transactional()
    public void assignDriverByUsername(String username, Long idRoute) throws ToursException{       
        try{
            Optional<Route> route = Optional.of((Route)this.myRepository.repoGetById(Route.class, idRoute)); 
            Optional<DriverUser> driver = this.myRepository.getDriverByUsername(username);
            route.get().addDriver(driver.get());
            myRepository.repoUpdate(route.get());
        }
        catch(NullPointerException e){
            throw new ToursException("No pudo realizarse la asignación");
        }
        catch (Exception e) {
            throw new ToursException("No pudo realizarse la asignación");
        }
    }

    @Transactional()
    public void assignTourGuideByUsername(String username, Long idRoute) throws ToursException{        
        try{
            Optional<Route> route = Optional.of((Route)this.myRepository.repoGetById(Route.class, idRoute)); 
            Optional<TourGuideUser> tourguide = this.myRepository.getTourGuideByUsername(username);
            route.get().addTourGuide(tourguide.get());
            myRepository.repoUpdate(route.get());
        }
        catch(NullPointerException e){
            throw new ToursException("No pudo realizarse la asignación");
        }
        catch (Exception e) {
            throw new ToursException("No pudo realizarse la asignación");
        }
    }

    @Transactional()
    public Supplier createSupplier(String businessName, String authorizationNumber) throws ToursException{
        Supplier spnew = new Supplier(businessName, authorizationNumber);
        return (Supplier)this.myRepository.repoPersist(spnew);
    }
    
    @Transactional()
    public Service addServiceToSupplier(String name, float price, String description, Supplier supplier) throws ToursException{
        Service sv = new Service(name, price, description, supplier);
        return (Service)this.myRepository.repoPersist(sv);
    }

    @Transactional(readOnly = true)
    public Service updateServicePriceById(Long id, float newPrice) throws ToursException{
        Service serv = (Service)this.myRepository.repoGetById(Service.class, id);
        if(serv==null){
            throw new ToursException("No existe el producto");
        }
        serv.setPrice(newPrice);
        return serv;
    }

    @Transactional(readOnly = true)
    public Optional<Supplier> getSupplierById(Long id){
        return Optional.of((Supplier)myRepository.repoGetById(Supplier.class, id)); 
    }
    
    public Optional<Supplier> getSupplierByAuthorizationNumber(String authorizationNumber){
        return this.myRepository.getSupplierByAuthorizationNumber(authorizationNumber);
    }

    public Optional<Service> getServiceByNameAndSupplierId(String name, Long id) throws ToursException{
        return this.myRepository.getServiceByNameAndSupplierId(name,id);
    }
    
    @Transactional()
    public Purchase createPurchase(String code, Route route, User user) throws ToursException{
        long comprasderuta = this.myRepository.getNPurchaseOfRoute(route); 
        if(comprasderuta < route.getMaxNumberUsers()){       
            Purchase prc =  new Purchase(code, route, user);
            return (Purchase)this.myRepository.repoPersist(prc);
        }
        else{
            throw new ToursException("No puede realizarse la compra");
        }
    }

    
    @Transactional()
    public Purchase createPurchase(String code, Date date, Route route, User user) throws ToursException{ 
        Long comprasderuta = this.myRepository.getNPurchaseOfRoute(route); 
        if(comprasderuta < route.getMaxNumberUsers()){       
            Purchase prc =  new Purchase(code, date, route, user);
            return (Purchase)this.myRepository.repoPersist(prc);
        }
        else{
            throw new ToursException("No puede realizarse la compra");
        }
    }

    @Transactional()
    public ItemService addItemToPurchase(Service service, int quantity, Purchase purchase) throws ToursException{
        ItemService its = new ItemService(quantity, purchase, service);
        purchase.addItemServiceList(its);
        service.addItemServiceList(its);
        return (ItemService)this.myRepository.repoPersist(its);
    }

    @Transactional()
    public Optional<Purchase> getPurchaseByCode(String code){
        return this.myRepository.getPurchaseByCode(code);
    }
    
    @Transactional()
    public void deletePurchase(Purchase purchase) throws ToursException{
        this.myRepository.repoDelete(purchase);
    }

    @Transactional()
    public Review addReviewToPurchase(int rating, String comment, Purchase purchase) throws ToursException{
        Review rev = new Review(rating,comment,purchase);
        purchase.addReview(rev);
        this.myRepository.repoPersist(rev);
        return rev;

    }


    // CONSULTAS HQL
    @Transactional(readOnly = true)
    public List<Purchase> getAllPurchasesOfUsername(String username){
        List<Purchase> ls = this.myRepository.getAllPurchasesOfUsername(username);
        return ls;
    }

    @Transactional(readOnly = true)
    public List<User> getUserSpendingMoreThan(float mount){        
        List<User> ls = this.myRepository.getUserSpendingMoreThan(mount);
        return ls;
    }

    @Transactional(readOnly = true)
    public List<Supplier> getTopNSuppliersInPurchases(int n){
        List<Supplier> ls = this.myRepository.getTopNSuppliersInPurchases(n);
        return ls;
    }

    @Transactional(readOnly = true)
    public List<Purchase> getTop10MoreExpensivePurchasesInServices(){
        List<Purchase> ls = this.myRepository.getTop10MoreExpensivePurchasesInServices();
        return ls;
    }

    @Transactional(readOnly = true)
    public List<User> getTop5UsersMorePurchases(){
        List<User> ls = this.myRepository.getTop5UsersMorePurchases();
        return ls;
    }

    @Transactional(readOnly = true)
    public long getCountOfPurchasesBetweenDates(Date start, Date end){
        long ls=0;
        ls = this.myRepository.getCountOfPurchasesBetweenDates(start, end);
        return ls;
    }

    @Transactional(readOnly = true)
    public List<Route> getRoutesWithStop(Stop stop){
        List<Route> ls = new ArrayList<Route>();
        ls = this.myRepository.getRoutesWithStop(stop);
        return ls;
    }

    @Transactional(readOnly = true)
    public Long getMaxStopOfRoutes(){
        long ls=0;
        ls = this.myRepository.getMaxStopOfRoutes();
        return ls;
    }

    @Transactional(readOnly = true)
    public List<Route> getRoutsNotSell(){
        List<Route> ls = this.myRepository.getRoutsNotSell();
        return ls;
    }

    @Transactional(readOnly = true)
    public List<Route> getTop3RoutesWithMaxRating(){
        List<Route> ls = this.myRepository.getTop3RoutesWithMaxRating();
        return ls;
    }

    @Transactional(readOnly = true)
    public Service getMostDemandedService(){
        return this.myRepository.getMostDemandedService();
    }

    @Transactional(readOnly = true)
    public List<Service> getServiceNoAddedToPurchases(){
        return this.myRepository.getServiceNoAddedToPurchases();
    }

    @Transactional(readOnly = true)
    public List<TourGuideUser> getTourGuidesWithRating1(){
        return this.myRepository.getTourGuidesWithRating1();
    }

    public ToursServiceImpl (ToursRepository repository){
        this.myRepository = repository;       
    }

    public ToursServiceImpl (){           
    }
    
}
 