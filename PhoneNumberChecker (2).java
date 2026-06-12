/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author sammy
 */
import java.util.regex.Pattern;

public class PhoneNumberChecker {
    public static boolean isNumberValid(String cellPhone) {
        return cellPhone != null && Pattern.matches("\\+27\\d{9}", cellPhone);
    }
}