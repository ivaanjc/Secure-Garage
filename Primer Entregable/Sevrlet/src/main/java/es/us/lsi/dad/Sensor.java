package es.us.lsi.dad;

import java.util.Objects;

public class Sensor {

	private Integer idSensor;
	private Double valor;

	public Integer getIdSensor() {
		return idSensor;
	}

	public void setIdSensor(Integer idSensor) {
		this.idSensor = idSensor;
	}

	public Double getValor() {
		return valor;
	}

	public void setValor(Double valor) {
		this.valor = valor;
	}

	@Override
	public int hashCode() {
		return Objects.hash(idSensor, valor);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Sensor other = (Sensor) obj;
		return Objects.equals(idSensor, other.idSensor) && Objects.equals(valor, other.valor);
	}

	@Override
	public String toString() {
		return "Sensor [idSensor=" + idSensor + ", valor=" + valor + ", getIdSensor()=" + getIdSensor()
				+ ", getValor()=" + getValor() + ", hashCode()=" + hashCode() + ", getClass()=" + getClass()
				+ ", toString()=" + super.toString() + "]";
	}

	public Sensor() {
		super();
	}

}
