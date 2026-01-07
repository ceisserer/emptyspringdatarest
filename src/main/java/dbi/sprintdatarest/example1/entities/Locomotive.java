package dbi.sprintdatarest.example1.entities;

import org.springframework.data.jpa.domain.AbstractPersistable;

import jakarta.persistence.Entity;


// Entitäten wie gewohnt
// als Vereinfachung bietet Spring die Basisklasse AbstactPersistable an,
// in welcher die ID-Property bereits enthalten sind.
// Sie kann aber auch wie gewohnt manuell über @Id / @GeneratedValue manuell deklariert werden.

@Entity
public class Locomotive extends AbstractPersistable<Long> {
    String model;
    String serialNumber;
    int weight;

    public String getModel() {
        return model;
    }
    public void setModel(String model) {
        this.model = model;
    }
    public String getSerialNumber() {
        return serialNumber;
    } 
    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }
    public int getWeight() {
        return weight;
    }
    public void setWeight(int weight) {
        this.weight = weight;
    }
}
