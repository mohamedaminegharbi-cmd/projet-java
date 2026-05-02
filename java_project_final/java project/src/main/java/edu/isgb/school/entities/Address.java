package edu.isgb.school.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "t_address")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PK_ADDRESS")
    private Integer idAddress;

    @Column(name = "cl_street")
    private String street;

    @Column(name = "cl_city")
    private String city;

    @Column(name = "cl_postal_Code")
    private String postalCode;

    public Address() {}

    public Address(Integer idAddress, String street, String city, String postalCode) {
        this.idAddress = idAddress;
        this.street = street;
        this.city = city;
        this.postalCode = postalCode;
    }

    public Integer getIdAddress() { return idAddress; }
    public void setIdAddress(Integer idAddress) { this.idAddress = idAddress; }

    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getPostalCode() { return postalCode; }
    public void setPostalCode(String postalCode) { this.postalCode = postalCode; }
}
