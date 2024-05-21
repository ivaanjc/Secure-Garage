package es.us.dad.mysql;

public class PlacaEntity {
    protected Integer idPlaca;
    protected Integer idSensor1;
    protected Integer idSensor2;
    protected Integer idServo;
    protected Integer idLed;
    protected Integer idSemaforo;

    public PlacaEntity(Integer idPlaca, Integer idSensor1, Integer idSensor2, Integer idServo, Integer idLed, Integer idSemaforo) {
        super();
        this.idPlaca = idPlaca;
        this.idSensor1 = idSensor1;
        this.idSensor2 = idSensor2;
        this.idServo = idServo;
        this.idLed = idLed;
        this.idSemaforo = idSemaforo;
    }

    public Integer getIdPlaca() {
        return idPlaca;
    }

    public void setIdPlaca(Integer idPlaca) {
        this.idPlaca = idPlaca;
    }

    public Integer getIdSensor1() {
        return idSensor1;
    }

    public void setIdSensor1(Integer idSensor1) {
        this.idSensor1 = idSensor1;
    }

    public Integer getIdSensor2() {
        return idSensor2;
    }

    public void setIdSensor2(Integer idSensor2) {
        this.idSensor2 = idSensor2;
    }

    public Integer getIdServo() {
        return idServo;
    }

    public void setIdServo(Integer idServo) {
        this.idServo = idServo;
    }

    public Integer getIdLed() {
        return idLed;
    }

    public void setIdLed(Integer idLed) {
        this.idLed = idLed;
    }

    public Integer getIdSemaforo() {
        return idSemaforo;
    }

    public void setIdSemaforo(Integer idSemaforo) {
        this.idSemaforo = idSemaforo;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((idPlaca == null) ? 0 : idPlaca.hashCode());
        result = prime * result + ((idSensor1 == null) ? 0 : idSensor1.hashCode());
        result = prime * result + ((idSensor2 == null) ? 0 : idSensor2.hashCode());
        result = prime * result + ((idServo == null) ? 0 : idServo.hashCode());
        result = prime * result + ((idLed == null) ? 0 : idLed.hashCode());
        result = prime * result + ((idSemaforo == null) ? 0 : idSemaforo.hashCode());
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
        if (idSensor1 == null) {
            if (other.idSensor1 != null)
                return false;
        } else if (!idSensor1.equals(other.idSensor1))
            return false;
        if (idSensor2 == null) {
            if (other.idSensor2 != null)
                return false;
        } else if (!idSensor2.equals(other.idSensor2))
            return false;
        if (idServo == null) {
            if (other.idServo != null)
                return false;
        } else if (!idServo.equals(other.idServo))
            return false;
        if (idLed == null) {
            if (other.idLed != null)
                return false;
        } else if (!idLed.equals(other.idLed))
            return false;
        if (idSemaforo == null) {
            if (other.idSemaforo != null)
                return false;
        } else if (!idSemaforo.equals(other.idSemaforo))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "PlacaEntity [idPlaca=" + idPlaca + ", idSensor1=" + idSensor1 + ", idSensor2=" + idSensor2
                + ", idServo=" + idServo + ", idLed=" + idLed + ", idSemaforo=" + idSemaforo + "]";
    }
}
