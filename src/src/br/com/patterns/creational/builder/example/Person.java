package src.br.com.patterns.creational.builder.example;

public class Person {

    private final String name;
    private final Integer age;
    private final String email;
    private final String phone;
    private final String address;


    private Person(Builder builder) {
        this.name = builder.name;
        this.age = builder.age;
        this.email = builder.email;
        this.phone = builder.phone;
        this.address = builder.address;
    }


    // ---------- Static Builder Class ----------
    public static class Builder {

        private final String name;
        private Integer age;
        private String email;
        private String phone;
        private String address;


        public Builder(String name) {
            this.name = name;
        }


        public Builder age(Integer age) {
            this.age = age;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public Builder address(String address) {
            this.address = address;
            return this;
        }

        public Person build() {
            return new Person(this);
        }
    }


    public String getName() {
        return name;
    }

    public Integer getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    @Override
    public String toString() {
        return """
            Person {
                name: '%s',
                age: %s,
                email: '%s',
                phone: '%s',
                address: '%s'
            }
            """.formatted(name, age, email, phone, address);
    }
}
