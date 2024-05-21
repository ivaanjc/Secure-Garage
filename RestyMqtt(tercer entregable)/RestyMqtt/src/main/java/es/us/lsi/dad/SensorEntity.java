package es.us.lsi.dad;

import java.util.Objects;

public class SensorEntity {
    private Integer id;
    private Integer status;
    private Long timestamp;
    private Double value;
    private Integer groupId; 
    private Integer nPlaca;// Nuevo parámetro

    // Constructor con todos los parámetros, incluyendo el nuevo parámetro groupId
    public SensorEntity(Integer id, Integer status, Long timestamp, Double value, Integer groupId,Integer nPlaca) {
        this.id = id;
        this.status = status;
        this.timestamp = timestamp;
        this.value = value;
        this.groupId = groupId;
        this.nPlaca = nPlaca;
    }
    
    // Constructor vacío
    public SensorEntity() {
        super();
    }
    
    // Getters y Setters para todos los atributos, incluyendo el nuevo parámetro groupId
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
        return nPlaca;
    }
    
    public void setNPlaca(Integer idPlaca) {
        this.nPlaca = idPlaca;
    }
    
    public Integer getgroupId() {
        return groupId;
    }
    
    public void setgroupId(Integer groupId) {
        this.groupId = groupId;
    }

    // Actualizar los métodos hashCode y equals para incluir el nuevo parámetro groupId
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + Objects.hash(groupId, nPlaca, id, status, timestamp, value);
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
        return Objects.equals(groupId, other.groupId) && Objects.equals(nPlaca, other.nPlaca)
                && Objects.equals(id, other.id) && Objects.equals(status, other.status)
                && Objects.equals(timestamp, other.timestamp) && Objects.equals(value, other.value);
    }
}
