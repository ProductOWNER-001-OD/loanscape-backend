package com.loanscape.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "counterparty")
public class Counterparty {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(unique = true, length = 20)
    private String lei;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CounterpartyType type;

    @Column(length = 2)
    private String countryCode;

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getLei() { return lei; }
    public CounterpartyType getType() { return type; }
    public String getCountryCode() { return countryCode; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setLei(String lei) { this.lei = lei; }
    public void setType(CounterpartyType type) { this.type = type; }
    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }
}
