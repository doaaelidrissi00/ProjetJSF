package ma.fsr.jakartaee.converters;
import ma.fsr.jakartaee.models.Surface;
import ma.fsr.jakartaee.models.Terrain;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;

@FacesConverter(value="TerrainConverter") 
public class TerrainConverter implements Converter<Terrain>  
{ 
	@Override
	public Terrain getAsObject(FacesContext context, UIComponent component, String value) {
		return new Terrain(value, Surface.BETON);
	}
	
	@Override
	public String getAsString(FacesContext context, UIComponent component, Terrain value) {
		return value!=null?value.getCode():null;//:null;//:"";
	}
}

