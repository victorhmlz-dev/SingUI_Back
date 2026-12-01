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
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 *
 * @author javi
 */
@Entity
@Table(name = "res_users")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "ResUsers.findAll", query = "SELECT r FROM ResUsers r"),
    @NamedQuery(name = "ResUsers.findById", query = "SELECT r FROM ResUsers r WHERE r.id = :id"),
    @NamedQuery(name = "ResUsers.findByName", query = "SELECT r FROM ResUsers r WHERE r.name = :name"),
    @NamedQuery(name = "ResUsers.findByLastname", query = "SELECT r FROM ResUsers r WHERE r.lastname = :lastname"),
    @NamedQuery(name = "ResUsers.findByEmail", query = "SELECT r FROM ResUsers r WHERE r.email = :email"),
    @NamedQuery(name = "ResUsers.findByPhone", query = "SELECT r FROM ResUsers r WHERE r.phone = :phone"),
    @NamedQuery(name = "ResUsers.findByLogin", query = "SELECT r FROM ResUsers r WHERE r.login = :login"),
    @NamedQuery(name = "ResUsers.findByRol", query = "SELECT r FROM ResUsers r WHERE r.rol = :rol"),
    @NamedQuery(name = "ResUsers.findByVisits", query = "SELECT r FROM ResUsers r WHERE r.visits = :visits"),
    @NamedQuery(name = "ResUsers.findByStatus", query = "SELECT r FROM ResUsers r WHERE r.status = :status"),
    @NamedQuery(name = "ResUsers.findBySpent", query = "SELECT r FROM ResUsers r WHERE r.spent = :spent")})
public class ResUsers implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "name")
    private String name;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "lastname")
    private String lastname;
    // @Pattern(regexp="[a-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[a-z0-9!#$%&'*+/=?^_`{|}~-]+)*@(?:[a-z0-9](?:[a-z0-9-]*[a-z0-9])?\\.)+[a-z0-9](?:[a-z0-9-]*[a-z0-9])?", message="Invalid email")//if the field contains email address consider using this annotation to enforce field validation
    @Size(max = 255)
    @Column(name = "email")
    private String email;
    // @Pattern(regexp="^\\(?(\\d{3})\\)?[- ]?(\\d{3})[- ]?(\\d{4})$", message="Invalid phone/fax format, should be as xxx-xxx-xxxx")//if the field contains phone or fax number consider using this annotation to enforce field validation
    @Size(max = 50)
    @Column(name = "phone")
    private String phone;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "login")
    private String login;
    @Size(max = 100)
    @Column(name = "rol")
    private String rol;
    @Column(name = "visits")
    private Integer visits;
    @Size(max = 50)
    @Column(name = "status")
    private String status;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "spent")
    private BigDecimal spent;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "employeeId", fetch = FetchType.EAGER)
    private List<DmmOrder> dmmOrderList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "customerId", fetch = FetchType.EAGER)
    private List<DmmOrder> dmmOrderList1;

    public ResUsers() {
    }

    public ResUsers(Integer id) {
        this.id = id;
    }

    public ResUsers(Integer id, String name, String lastname, String login) {
        this.id = id;
        this.name = name;
        this.lastname = lastname;
        this.login = login;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public Integer getVisits() {
        return visits;
    }

    public void setVisits(Integer visits) {
        this.visits = visits;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public BigDecimal getSpent() {
        return spent;
    }

    public void setSpent(BigDecimal spent) {
        this.spent = spent;
    }

    @XmlTransient
    @JsonbTransient
    public List<DmmOrder> getDmmOrderList() {
        return dmmOrderList;
    }

    public void setDmmOrderList(List<DmmOrder> dmmOrderList) {
        this.dmmOrderList = dmmOrderList;
    }

    @XmlTransient
    @JsonbTransient
    public List<DmmOrder> getDmmOrderList1() {
        return dmmOrderList1;
    }

    public void setDmmOrderList1(List<DmmOrder> dmmOrderList1) {
        this.dmmOrderList1 = dmmOrderList1;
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
        if (!(object instanceof ResUsers)) {
            return false;
        }
        ResUsers other = (ResUsers) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Entities.ResUsers[ id=" + id + " ]";
    }
    
}
