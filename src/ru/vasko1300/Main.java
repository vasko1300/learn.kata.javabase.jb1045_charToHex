package ru.vasko1300;

public class Main {
    static void main(String[] args) {
        String text = "Я учусь в KatAcademy";
        System.out.println(charToHex(text));;
    }

    public static String charToHex (String text) {
        StringBuilder hexString = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            hexString.append(Integer.toHexString(text.charAt(i))).append(" ");
        }
        if (hexString.length() > 0) {
            hexString.deleteCharAt(hexString.length() - 1);
        }
        return hexString.toString().toUpperCase();
    }
}
