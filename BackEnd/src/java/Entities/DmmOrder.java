/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entities;

import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 *
 * @author javi
 */
@Entity
@Table(name = "dmm_order")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "DmmOrder.findAll", query = "SELECT d FROM DmmOrder d"),
    @NamedQuery(name = "DmmOrder.findById", query = "SELECT d FROM DmmOrder d WHERE d.id = :id"),
    @NamedQuery(name = "DmmOrder.findByDate", query = "SELECT d FROM DmmOrder d WHERE d.date = :date"),
    @NamedQuery(name = "DmmOrder.findByStatus", query = "SELECT d FROM DmmOrder d WHERE d.status = :status"),
    @NamedQuery(name = "DmmOrder.findByTotal", query = "SELECT d FROM DmmOrder d WHERE d.total = :total"),
    @NamedQuery(name = "DmmOrder.findByPayMethod", query = "SELECT d FROM DmmOrder d WHERE d.payMethod = :payMethod")})
public class DmmOrder implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "date")
    @Temporal(TemporalType.DATE)
    private Date date;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "status")
    private String status;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "total")
    private BigDecimal total;
    @Size(max = 50)
    @Column(name = "pay_method")
    private String payMethod;
    @JoinTable(name = "dmm_order_product_rel", joinColumns = {
        @JoinColumn(name = "order_id", referencedColumnName = "id")}, inverseJoinColumns = {
        @JoinColumn(name = "product_id", referencedColumnName = "id")})
    @ManyToMany(fetch = FetchType.EAGER)
    private List<DmmProduct> dmmProductList;
    @JoinColumn(name = "employee_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    private ResUsers employeeId;
    @JoinColumn(name = "customer_id", referencedColumnName = "id")
    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    private ResUsers customerId;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "orderId", fetch = FetchType.EAGER)
    private List<DmmTable> dmmTableList;

    public DmmOrder() {
    }

    public DmmOrder(Integer id) {
        this.id = id;
    }

    public DmmOrder(Integer id, Date date, String status, BigDecimal total) {
        this.id = id;
        this.date = date;
        this.status = status;
        this.total = total;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public String getPayMethod() {
        return payMethod;
    }

    public void setPayMethod(String payMethod) {
        this.payMethod = payMethod;
    }

    @XmlTransient
    @JsonbTransient

    public List<DmmProduct> getDmmProductList() {
        return dmmProductList;
    }

    public void setDmmProductList(List<DmmProduct> dmmProductList) {
        this.dmmProductList = dmmProductList;
    }

    public ResUsers getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(ResUsers employeeId) {
        this.employeeId = employeeId;
    }

    public ResUsers getCustomerId() {
        return customerId;
    }

    public void setCustomerId(ResUsers customerId) {
        this.customerId = customerId;
    }

    @XmlTransient
    @JsonbTransient
    public List<DmmTable> getDmmTableList() {
        return dmmTableList;
    }

    public void setDmmTableList(List<DmmTable> dmmTableList) {
        this.dmmTableList = dmmTableList;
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
        if (!(object instanceof DmmOrder)) {
            return false;
        }
        DmmOrder other = (DmmOrder) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Entities.DmmOrder[ id=" + id + " ]";
    }
    
}
