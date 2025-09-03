package com.mobioapp.mitsubishi.utility;

import java.util.regex.Pattern;

import android.widget.EditText;


public class Validation {
	
	private static final String EMAIL_REGEX = "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";
    private static final String PHONE_REGEX = "\\d{4}-\\d{7}";
    
    
    private static final String REQUIRED_MSG = "required";
    private static final String EMAIL_MSG = "abc@abc.com/edu";
    private static final String PHONE_MSG = "0167-6#####1";
    
    
    public static boolean isEmailAddress(EditText editText, boolean required) {
        return isValid(editText, EMAIL_REGEX, EMAIL_MSG, required);
    }
    
    
    public static boolean isPhoneNumber(EditText editText, boolean required) {
        return isValid(editText, PHONE_REGEX, PHONE_MSG, required);
    }


	private static boolean isValid(EditText editText, String emailRegex,
			String emailMsg, boolean required) {
	
		String text = editText.getText().toString().trim();
        // clearing the error, if it was previously set by some other values
        editText.setError(null);
 
        // text required and editText is blank, so return false
        if ( required && !hasText(editText) ) return false;
 
        // pattern doesn't match so returning false
        if (required && !Pattern.matches(emailRegex, text)) {
            editText.setError(emailMsg);
            return false;
        };
 
        return true;
	}


	private static boolean hasText(EditText editText) {
		
		String text = editText.getText().toString().trim();
        editText.setError(null);
 
        // length 0 means there is no text
        if (text.length() == 0) {
            //editText.setError("");
            return false;
        }
 
        return true;
		
		
	}

}


