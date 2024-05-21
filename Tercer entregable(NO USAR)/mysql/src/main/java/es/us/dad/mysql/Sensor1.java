package es.us.dad.mysql;

import java.util.Objects;

public class Sensor1 {
    private Integer id;
    private Integer status;
    private Long timestamp;
    private Double value;
    private Integer idPlaca;
    
    public Sensor1(Integer id, Integer status, Long timestamp, Double value, Integer idPlaca) {
        this.id = id;
        this.status = status;
        this.timestamp = timestamp;
        this.value = value;
        this.idPlaca = idPlaca;
    }
    
    public Sensor1() {
        super();
    }
    
    public Integer getid() {
        return id;
    }
    
    public void setid(Integer id) {
        this.id = id;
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
        result = prime * result + Objects.hash(idPlaca, id, status, timestamp, value);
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
        Sensor1 other = (Sensor1) obj;
        return Objects.equals(idPlaca, other.idPlaca) && Objects.equals(id, other.id)
                && Objects.equals(status, other.status) && Objects.equals(timestamp, other.timestamp)
                && Objects.equals(value, other.value);
    }
}
