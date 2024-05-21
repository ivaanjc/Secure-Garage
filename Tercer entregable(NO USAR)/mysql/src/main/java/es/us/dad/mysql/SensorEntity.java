package es.us.dad.mysql;

import java.util.Objects;

public class SensorEntity {
    private Integer idSensor;
    private Integer status;
    private Long timestamp;
    private Double value;
    private Integer idPlaca;
    
    public SensorEntity(Integer idSensor, Integer status, Long timestamp, Double value, Integer idPlaca) {
        this.idSensor = idSensor;
        this.status = status;
        this.timestamp = timestamp;
        this.value = value;
        this.idPlaca = idPlaca;
    }
    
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
        return idPlaca;
    }
    
    public void setIdPlaca(Integer idPlaca) {
        this.idPlaca = idPlaca;
    }
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + Objects.hash(idPlaca, idSensor, status, timestamp, value);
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
        return Objects.equals(idPlaca, other.idPlaca) && Objects.equals(idSensor, other.idSensor)
                && Objects.equals(status, other.status) && Objects.equals(timestamp, other.timestamp)
                && Objects.equals(value, other.value);
    }
}
