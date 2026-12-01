/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entities;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;

/**
 *
 * @author javi
 */
@Entity
@Table(name = "dmm_table")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "DmmTable.findAll", query = "SELECT d FROM DmmTable d"),
    @NamedQuery(name = "DmmTable.findById", query = "SELECT d FROM DmmTable d WHERE d.id = :id"),
    @NamedQuery(name = "DmmTable.findByNumber", query = "SELECT d FROM DmmTable d WHERE d.number = :number"),
    @NamedQuery(name = "DmmTable.findByCapacity", query = "SELECT d FROM DmmTable d WHERE d.capacity = :capacity"),
    @NamedQuery(name = "DmmTable.findByLocation", query = "SELECT d FROM DmmTable d WHERE d.location = :location"),
    @NamedQuery(name = "DmmTable.findByStatus", query = "SELECT d FROM DmmTable d WHERE d.status = :status")})
public class DmmTable implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "number")
    private int number;
    @Basic(optional = false)
    @NotNull
    @Column(name = "capacity")
    private int capacity;
    @Size(max = 100)
    @Column(name = "location")
    private String location;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "status")
    private String status;
    @JoinColumn(name = "order_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    private DmmOrder orderId;

    public DmmTable() {
    }

    public DmmTable(Integer id) {
        this.id = id;
    }

    public DmmTable(Integer id, int number, int capacity, String status) {
        this.id = id;
        this.number = number;
        this.capacity = capacity;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public DmmOrder getOrderId() {
        return orderId;
    }

    public void setOrderId(DmmOrder orderId) {
        this.orderId = orderId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof DmmTable)) {
            return false;
        }
        DmmTable other = (DmmTable) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Entities.DmmTable[ id=" + id + " ]";
    }
    
}
