
interface Greeting {
    void greet(String name);


    public class AnonymClass implements Greeting {

        @Override
        public void greet(String name) {
            System.out.println("Hello " + name);
        }

        public static void main(String[] args) {
            Greeting englishGreeting = new AnonymClass();

            Greeting frenchGreeting = new Greeting() {
                @Override
                public void greet(String name) {
                    System.out.println("Bonjour " + name);

                }
            };
            englishGreeting.greet("John");
            frenchGreeting.greet("Pierre");
        }
    }
}
