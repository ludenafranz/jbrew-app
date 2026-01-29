package unl.edu.cc.jbrew.domain.common;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class Person extends Organization{
    @NotNull @NotEmpty
    private String firstName;
    @NotNull @NotEmpty
    private String lastName;

    private GenderType gender;

    public Person(){
        gender = GenderType.FEMALE;
        setCreationDate(LocalDate.now());
    }

    public Person(Long id,
                  LocalDate creationDate,
                  IdentificationType identificationType,
                  String identificationNumber,
                  String email,
                  @NotNull @NotEmpty String firstName,
                  @NotNull @NotEmpty String lastName,
                  GenderType gender) {
        super(id, null, creationDate, identificationType, identificationNumber, email);
        setFirstName(firstName);
        setLastName(lastName);
        setName(getFullName());
        this.gender = gender;
    }

    private String getFullName() {
        return getFirstName()+ " " + getLastName();
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName.toUpperCase().trim();
    }

    public GenderType getGender() {
        return gender;
    }

    public void setGender(GenderType gender) {
        this.gender = gender;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName.toUpperCase().trim();
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("Person{");
        sb.append("firstName='").append(firstName).append('\'');
        sb.append(", lastName='").append(lastName).append('\'');
        sb.append(", gender=").append(gender);
        sb.append(", ").append(super.toString());
        sb.append('}');
        return sb.toString();
    }
}
