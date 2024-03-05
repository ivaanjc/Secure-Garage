package es.us.lsi.dad;

import java.util.Objects;

public class Actuator {
    private Integer idActuator;
    private Boolean isActive;

    public Actuator() {
        super();
    }



    public Integer getIdActuator() {
        return idActuator;
    }

    public void setIdActuator(Integer idActuator) {
        this.idActuator = idActuator;
    }

    public boolean isActivo() {
        return isActive;
    }

    public void setActivo(Boolean isActive) {
        this.isActive = isActive;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idActuator, isActive);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Actuator actuator = (Actuator) obj;
        return isActive == actuator.isActive && Objects.equals(idActuator, actuator.idActuator);
    }

    @Override
    public String toString() {

    	String res;
    	if(isActive) {
    		res="SI";
    	}else {
    			res="NO";
    	}
    	
        return "Actuador [idActuador=" + idActuator + ", estaActivo=" + res + "]";
    }
}
