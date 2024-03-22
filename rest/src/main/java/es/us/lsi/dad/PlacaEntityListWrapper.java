package es.us.lsi.dad;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class PlacaEntityListWrapper {
    private List<PlacaEntity> placaList;

    public PlacaEntityListWrapper() {
        super();
    }

    public PlacaEntityListWrapper(Collection<PlacaEntity> placaList) {
        super();
        this.placaList = new ArrayList<PlacaEntity>(placaList);
    }

    public PlacaEntityListWrapper(List<PlacaEntity> placaList) {
        super();
        this.placaList = new ArrayList<PlacaEntity>(placaList);
    }

    public List<PlacaEntity> getPlacaList() {
        return placaList;
    }

    public void setPlacaList(List<PlacaEntity> placaList) {
        this.placaList = placaList;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((placaList == null) ? 0 : placaList.hashCode());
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
        PlacaEntityListWrapper other = (PlacaEntityListWrapper) obj;
        if (placaList == null) {
            if (other.placaList != null)
                return false;
        } else if (!placaList.equals(other.placaList))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "PlacaEntityListWrapper [placaList=" + placaList + "]";
    }
}
