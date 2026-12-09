/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package za.ac.tut.ejb.bl;

import java.util.List;
import javax.annotation.security.RolesAllowed;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import za.ac.tut.entity.HomeAffairs;

/**
 *
 * @author Future
 */
@Stateless
public class HomeAffairsFacade extends AbstractFacade<HomeAffairs> implements HomeAffairsFacadeLocal {

    @PersistenceContext(unitName = "HomeAffairsEJBModulePU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public HomeAffairsFacade() {
        super(HomeAffairs.class);
    }
    
    @RolesAllowed("data_capturer")
    @Override
    public void create(HomeAffairs entity) {
        super.create(entity); //To change body of generated methods, choose Tools | Templates.
    }

    @RolesAllowed("manager")
    @Override
    public Long countIdCaptured(String name) {
        String queryStr = "SELECT COUNT(h.idNums) FROM HomeAffairs h WHERE h.name = :name";
        Query query = em.createQuery(queryStr);
        query.setParameter("name", name);
        Long number = (Long)query.getSingleResult();
        return number;
    }

    @Override
    public Boolean isValidID(String idNum) {
        if (idNum == null || !idNum.matches("[0-9]{13}")) {
            return false;
        }

        int sum = 0;
        for (int i = 0; i < idNum.length(); i++) {
            int digit = idNum.charAt(i) - '0';
            if (i % 2 == 1) {
                digit *= 2;
                if (digit > 9) {
                    digit -= 9;
                }
            }
            sum += digit;
        }

        return sum % 10 == 0;
    }
    
    @RolesAllowed("manager")
    @Override
    public List<HomeAffairs> findAll() {
        String queryStr = "SELECT h FROM HomeAffairs h";
        Query query = em.createQuery(queryStr);
        List<HomeAffairs> list = query.getResultList();
        return list;
    }
    
}
