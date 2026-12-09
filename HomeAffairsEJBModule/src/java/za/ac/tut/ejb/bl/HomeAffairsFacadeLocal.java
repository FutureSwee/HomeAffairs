/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package za.ac.tut.ejb.bl;

import java.util.List;
import javax.ejb.Local;
import za.ac.tut.entity.HomeAffairs;
import za.ac.tut.exception.IdentificationCheckException;
import za.ac.tut.exception.InvalidIDException;

/**
 *
 * @author Future
 */
@Local
public interface HomeAffairsFacadeLocal {

    void create(HomeAffairs homeAffairs)throws IdentificationCheckException;

    void edit(HomeAffairs homeAffairs);

    void remove(HomeAffairs homeAffairs);

    HomeAffairs find(Object id);

    List<HomeAffairs> findAll();

    List<HomeAffairs> findRange(int[] range);

    int count();
    
    Long countIdCaptured(String name);
    Boolean isValidID(String idNum) throws InvalidIDException;
    
    
    
}
