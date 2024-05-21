package es.us.lsi.dad;

public class PlacaEntity {
	protected Integer idPlaca;
	protected Integer idSensor;
	protected Integer idActuator;
	
	
	public PlacaEntity(Integer idplaca, Integer idSensor, Integer idActuator) {
		super();
		this.idPlaca = idplaca;
		this.idSensor=idSensor;
		this.idActuator=idActuator;
	}
	
	public PlacaEntity(){
		super();
	}
	
	public Integer getIdPlaca() {
		return idPlaca;
	}
	
	public void setIdPlaca(Integer id) {
		this.idPlaca= id;
	}
	public Integer getIdSensor() {
	    return idSensor;
	}

	public void setIdSensor(Integer idSensor) {
	    this.idSensor = idSensor;
	}

	public Integer getIdActuator() {
	    return idActuator;
	}

	public void setIdActuator(Integer idActuator) {
	    this.idActuator = idActuator;
	}


	@Override
	public int hashCode() {
	    final int prime = 31;
	    int result = 1;
	    result = prime * result + ((idPlaca == null) ? 0 : idPlaca.hashCode());
	    result = prime * result + ((idSensor == null) ? 0 : idSensor.hashCode());
	    result = prime * result + ((idActuator == null) ? 0 : idActuator.hashCode());
	    return result;
	}


	@Override
	public boolean equals(Object obj) {
	    if (this == obj)
	        return true;
	    if (obj == null)
	        return false;
	    if (getClass() != obj.getClass())
	        return false;
	    PlacaEntity other = (PlacaEntity) obj;
	    if (idPlaca == null) {
	        if (other.idPlaca != null)
	            return false;
	    } else if (!idPlaca.equals(other.idPlaca))
	        return false;
	    if (idSensor == null) {
	        if (other.idSensor != null)
	            return false;
	    } else if (!idSensor.equals(other.idSensor))
	        return false;
	    if (idActuator == null) {
	        if (other.idActuator != null)
	            return false;
	    } else if (!idActuator.equals(other.idActuator))
	        return false;
	    return true;
	}

	
	
	
	

}
