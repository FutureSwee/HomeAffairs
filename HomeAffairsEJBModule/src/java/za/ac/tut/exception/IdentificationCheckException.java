/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package za.ac.tut.exception;

import javax.ejb.EJBException;

/**
 *
 * @author Future
 */
public class IdentificationCheckException extends EJBException {

    public IdentificationCheckException(String message) {
        super(message);
    }

   
}
