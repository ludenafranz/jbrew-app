package unl.edu.cc.jbrew.business;

import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import unl.edu.cc.jbrew.business.service.RoleRepository;
import unl.edu.cc.jbrew.business.service.UserRepository;
import unl.edu.cc.jbrew.domain.security.Role;
import unl.edu.cc.jbrew.domain.security.User;
import unl.edu.cc.jbrew.exception.AlreadyEntityException;
import unl.edu.cc.jbrew.exception.CredentialInalidException;
import unl.edu.cc.jbrew.exception.EncryptorException;
import unl.edu.cc.jbrew.exception.EntityNotFoundException;
import unl.edu.cc.jbrew.util.EncryptorManager;

import java.io.Serializable;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;


@Stateless
public class SecurityFacade implements Serializable {
    @Inject
    private UserRepository userRepository;
    @Inject
    private RoleRepository roleRepository ;

    public User createUser(User user) throws EncryptorException, AlreadyEntityException {
        String pwEncripter = EncryptorManager.encrypt(user.getPassword());
        user.setPassword(pwEncripter);
        try{
            userRepository.find(user.getName());
        } catch (EntityNotFoundException e){
            User userpersistens = userRepository.save(user);
            return userpersistens;
        }
        throw new AlreadyEntityException("Usuario con nombre existente");
    }

    public User updateUser(User user) throws AlreadyEntityException, EncryptorException {
        if (user.getId() == null){
            return createUser(user);
        }
        String pwdEncrypted = EncryptorManager.encrypt(user.getPassword());
        user.setPassword(pwdEncrypted);
        try {
            User userFound = userRepository.find(user.getName());
            if  (!userFound.getId().equals(user.getId())){
                throw new AlreadyEntityException("Ya existe otro usuario con ese nombre");
            }
        } catch (EntityNotFoundException ignored) {
        }
        return userRepository.save(user);
    }


    public User auhtenticate(String name, String password){
        try{
            User userFound = userRepository.find(name);
            String pwdEncriptado = EncryptorManager.encrypt(password);
            if(userFound.getPassword().equals(pwdEncriptado)){
                return userFound;
            }
            throw new CredentialInalidException();
        }catch (EntityNotFoundException e){
            throw new CredentialInalidException();
        } catch (EncryptorException e) {
            throw new CredentialInalidException("Credenciales incorrecta",e);
        }
    }

    public Set<Role> findAllRolesWithPermission(){
        return roleRepository.findAllWithPermissions();
    }

    public Set<Role> findRoleWithPermissionByUser(Long userId) throws EntityNotFoundException{
        User user = userRepository.find(userId);
        //simulacion de usuarios con el rol ADMIN
        Role role = roleRepository.find("ADMIN");
        Set<Role> roles = new LinkedHashSet<>();
        roles.add(role);
        return roles;
    }

    public List<User> findUsers(String criteria) throws EntityNotFoundException {
        return userRepository.findWithLike(criteria);
    }

    public User findUser(Long userId) throws EntityNotFoundException {
        return  userRepository.find(userId);
    }

}
