package unl.edu.cc.jbrew.business;

import jakarta.inject.Inject;
import unl.edu.cc.jbrew.domain.security.User;
import unl.edu.cc.jbrew.exception.CredentialInalidException;
import unl.edu.cc.jbrew.exception.EncryptorException;

import static org.junit.jupiter.api.Assertions.*;
class SecurityFacadeTest {

//    @Inject
//    SecurityFacade securityFacade;
//
//    @org.junit.jupiter.api.Test
//    void createUser() throws EncryptorException {
//        //SecurityFacade securityFacade = new SecurityFacade();
//        User user = new User(null, "mag.giver", "12345678");
//        User userCreated = securityFacade.createUser(user);
//        assertNotNull(userCreated.getId());
//        assertEquals(2, userCreated.getId());
//    }
//
//    @org.junit.jupiter.api.Test
//    void auhtenticate() {
//        //SecurityFacade securityFacade = new SecurityFacade();
//        User user = securityFacade.auhtenticate("admin", "12345678");
//        System.out.println("Usuario autenticado: " + user);
//        assertNotNull(user);
//    }
//
//    @org.junit.jupiter.api.Test
//    void auhtenticateWithCredentialInvalidException() {
//        //SecurityFacade securityFacade = new SecurityFacade();
//        try {
//            User user = securityFacade.auhtenticate("admin", "12678");
//        } catch (CredentialInalidException e) {
//            assertNotNull(e);
//        }
//    }
//
//    @org.junit.jupiter.api.Test
//    void findAllRolesWithPermission() {
//    }
//
//    @org.junit.jupiter.api.Test
//    void findRoleWithPermissionByUser() {
//    }
}