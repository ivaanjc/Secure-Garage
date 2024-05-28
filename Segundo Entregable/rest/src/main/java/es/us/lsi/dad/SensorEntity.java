package es.us.lsi.dad;

import java.util.Objects;

public class SensorEntity {
    private Integer idSensor;
    private Integer status;
    private Long timestamp;
    private Double value;
    private Integer idGroup; 
    private Integer nPlaca;

    public SensorEntity(Integer idSensor, Integer status, Long timestamp, Double value, Integer idGroup,Integer nPlaca) {
        this.idSensor = idSensor;
        this.status = status;
        this.timestamp = timestamp;
        this.value = value;
        this.idGroup = idGroup;
        this.nPlaca = nPlaca;
    }
    
    // Constructor vacío
    public SensorEntity() {
        super();
    }
    
    public Integer getIdSensor() {
        return idSensor;
    }
    
    public void setIdSensor(Integer idSensor) {
        this.idSensor = idSensor;
    }
    
    public Integer getStatus() {
        return status;
    }
    
    public void setStatus(Integer status) {
        this.status = status;
    }
    
    public Long getTimestamp() {
        return timestamp;
    }
    
    public void setTimestamp(Long timestamp) {
        this.timestamp = timestamp;
    }
    
    public Double getValue() {
        return value;
    }
    
    public void setValue(Double value) {
        this.value = value;
    }
    
    public Integer getIdPlaca() {
        return nPlaca;
    }
    
    public void setNPlaca(Integer idPlaca) {
        this.nPlaca = idPlaca;
    }
    
    public Integer getIdGroup() {
        return idGroup;
    }
    
    public void setIdGroup(Integer idGroup) {
        this.idGroup = idGroup;
    }

    // Actualizar los métodos hashCode y equals para incluir el nuevo parámetro idGroup
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + Objects.hash(idGroup, nPlaca, idSensor, status, timestamp, value);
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
        SensorEntity other = (SensorEntity) obj;
        return Objects.equals(idGroup, other.idGroup) && Objects.equals(nPlaca, other.nPlaca)
                && Objects.equals(idSensor, other.idSensor) && Objects.equals(status, other.status)
                && Objects.equals(timestamp, other.timestamp) && Objects.equals(value, other.value);
    }
}
