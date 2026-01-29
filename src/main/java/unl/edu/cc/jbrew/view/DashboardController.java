package unl.edu.cc.jbrew.view;

import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import unl.edu.cc.jbrew.business.JBrewFacade;
import unl.edu.cc.jbrew.domain.Product;
import unl.edu.cc.jbrew.view.security.UserSession;

import java.util.List;

@Named
@ViewScoped
public class DashboardController implements java.io.Serializable{

    private static final long serialVersionUID = 1L;

    @Inject
    private UserSession userSession;

    @Inject
    private JBrewFacade jBrewFacade;


    public DashboardController(){
    }

    public List<Product> getAllProducts(){
        return jBrewFacade.getAllProducts();
    }


}
