package es.us.lsi.dad;

import java.util.Objects;

public class ActuatorEntity {
    private Integer id;
    private Integer status;
    private Long timestamp;
    private Double value;
    private Integer groupId;
    private Integer nPlaca;  // Nuevo parámetro

    // Constructor con todos los parámetros, incluyendo el nuevo parámetro nPlaca
    public ActuatorEntity(Integer id, Integer status, Long timestamp, Double value, Integer groupId, Integer nPlaca) {
        this.id = id;
        this.status = status;
        this.timestamp = timestamp;
        this.value = value;
        this.groupId = groupId;
        this.nPlaca = nPlaca;
    }
    
    // Constructor vacío
    public ActuatorEntity() {
        super();
    }
    
    // Getters y Setters para todos los atributos, incluyendo el nuevo parámetro nPlaca
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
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
    
    public Integer getgroupId() {
        return groupId;
    }
    
    public void setGroupId(Integer groupId) {
        this.groupId = groupId;
    }

    public Integer getNPlaca() {
        return nPlaca;
    }

    public void setNPlaca(Integer nPlaca) {
        this.nPlaca = nPlaca;
    }

    // Actualizar los métodos hashCode y equals para incluir el nuevo parámetro nPlaca
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + Objects.hash(groupId, id, nPlaca, status, timestamp, value);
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
        ActuatorEntity other = (ActuatorEntity) obj;
        return Objects.equals(groupId, other.groupId) && Objects.equals(id, other.id)
                && Objects.equals(nPlaca, other.nPlaca) && Objects.equals(status, other.status)
                && Objects.equals(timestamp, other.timestamp) && Objects.equals(value, other.value);
    }
}
