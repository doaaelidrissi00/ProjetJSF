package ma.fsr.jakartaee.validators;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.FacesValidator;
import jakarta.faces.validator.Validator;
import jakarta.faces.validator.ValidatorException;

@FacesValidator(value="ObligatoireValidator") 
public class ObligatoireValidator implements Validator<Object> { 
 
    @Override 
    public void validate(FacesContext context, UIComponent component, Object value) throws ValidatorException 
    { 
        if(value==null || value.toString().trim().isEmpty()) 
        { 
            throw new ValidatorException( new FacesMessage(FacesMessage.SEVERITY_ERROR
                    ,"la valeur est obligatoire","détail"));
                        	
        } 
    }

}

