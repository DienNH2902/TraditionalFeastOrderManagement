/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tool;

/**
 *
 * @author ACER
 */
public interface Acceptable {
    String CUS_ID_VALID = "^[CcGgKk]\\d{4}$";
    String NAME_VALID = "^.{2,25}$";
    String PHONE_VALID = "^0\\d{9}$";
    String EMAIL_VALID = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
    String POSITIVE_INT_VALID = "^[1-9]\\d*$";
    String CONTINUE_ADDING_CUS_VALID = "^[YyNn]$";

    static boolean isValid(String data, String pattern) {
        return data.matches(pattern);
    }
}
