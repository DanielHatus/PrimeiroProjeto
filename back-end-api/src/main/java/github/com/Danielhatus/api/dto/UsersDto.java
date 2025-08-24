package github.com.Danielhatus.api.dto;

import java.util.Objects;

public class UsersDto
{
    private Long id;
    private String name;
    private String email;
    private String password;
    private String confirmPassword;

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(Long id){
        this.id=id;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        UsersDto usersDto = (UsersDto) o;
        return Objects.equals(getId(), usersDto.getId()) && Objects.equals(getName(), usersDto.getName()) && Objects.equals(getEmail(), usersDto.getEmail()) && Objects.equals(getPassword(), usersDto.getPassword()) && Objects.equals(getConfirmPassword(), usersDto.getConfirmPassword());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getName(), getEmail(), getPassword(), getConfirmPassword());
    }
}

