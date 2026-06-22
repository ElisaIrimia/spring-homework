public class Hello {
    public static void main(String[] args) {

        class Student {
            private String name;
            private String email;
            private double medie;

            public String getEmail() {
                return email;
            }

            public void setEmail(String email) {
                this.email = email;
            }

            public double getMedie() {
                return medie;
            }

            public void setMedie(double medie) {
                this.medie = medie;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public Student(String email, double medie, String name) {
                this.email = email;
                this.medie = medie;
                this.name = name;
            }

            public Student(String name, String email, double medie) {
                this.name = name;
                this.email = email;
                this.medie = medie;

            }

            @Override
            public String toString() {
                return "Student{" +
                        "email='" + email + '\'' +
                        ", name='" + name + '\'' +
                        ", medie=" + medie +
                        '}';
            }
        }

