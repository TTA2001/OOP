public class Footballer {
    private String iSd;
    private String name;
    private String birthday;

    public Footballer(String id, String name, String birthday) {
        this.iSd = id;
        this.name = name;
        this.birthday = birthday;
    }

    public String getLastName() {
        return name.charAt(name.length() - 1) + "";
    }

    public String getGender() {
        int sum = 0;
        for (char c : iSd.toCharArray()) {
            if (Character.isDigit(c)) {
                sum += Character.getNumericValue(c);
            }
        }

        return (sum % 2 != 0) ? "male" : "female";
    }

    public static void main(String[] args) {
        Footballer footballer = new Footballer("12345", "John Doe", "1990-01-01");
        System.out.println("Last Name: " + footballer.getLastName());
        System.out.println("Gender: " + footballer.getGender());
    }
}
