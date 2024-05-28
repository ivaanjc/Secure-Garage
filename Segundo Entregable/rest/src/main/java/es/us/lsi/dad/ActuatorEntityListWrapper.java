package es.us.lsi.dad;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ActuatorEntityListWrapper {
    private List<ActuatorEntity> actuatorList;

    public ActuatorEntityListWrapper() {
        super();
    }

    public ActuatorEntityListWrapper(Collection<ActuatorEntity> actuatorList) {
        super();
        this.actuatorList = new ArrayList<>(actuatorList);
    }

    public ActuatorEntityListWrapper(List<ActuatorEntity> actuatorList) {
        super();
        this.actuatorList = new ArrayList<>(actuatorList);
    }

    public List<ActuatorEntity> getActuatorList() {
        return actuatorList;
    }

    public void setActuatorList(List<ActuatorEntity> actuatorList) {
        this.actuatorList = actuatorList;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((actuatorList == null) ? 0 : actuatorList.hashCode());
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
        ActuatorEntityListWrapper other = (ActuatorEntityListWrapper) obj;
        if (actuatorList == null) {
            if (other.actuatorList != null)
                return false;
        } else if (!actuatorList.equals(other.actuatorList))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "ActuatorEntityListWrapper [actuatorList=" + actuatorList + "]";
    }
}
