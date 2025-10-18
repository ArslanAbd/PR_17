public class Main{
    public static void main(String[] args) {

        String start = "Привет! Меня зовут ";

        StringBuilder hello = new StringBuilder(start); // создайте StringBuilder с началом start
        hello.append("Арслан"); // добавьте подстроку "<ваше имя>"
        hello.append(". Я из города "); // добавьте подстроку ". Я из города "
        hello.append("Зеленодольск."); // добавьте подстроку "<ваш город>."

        String asString = hello.toString();
        System.out.println(asString);
    }
}
