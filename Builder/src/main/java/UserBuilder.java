public class UserBuilder {
    private String firstName;
    private String lastName;
    private String email;

    public UserBuilder(String firstname, String lastName, String email) {
        this.firstName = firstname;
        this.lastName = lastName;
        this.email = email;
    }

    public static class Builder{
        private String firstName;
        private String lastName;
        private String email;

        public Builder firstName(String firstName){
            this.firstName = firstName;
            return this;
        }

        public Builder lastName(String lastName){
            this.lastName = lastName;
            return this;
        }

        public Builder email(String email){
            this.email = email;
            return this;
        }

        public UserBuilder build(){
            return new UserBuilder(firstName,lastName,email);
        }

    }

    public void setEmail(String email) {
        this.email = email;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public String getEmail() {
        return email;
    }
    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }
}
