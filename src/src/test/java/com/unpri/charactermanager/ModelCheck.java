
package com.unpri.charactermanager.model;

public class ModelCheck {

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("   CHARACTER MANAGER MODEL CHECK");
        System.out.println("==================================");

        // Membuat CharacterManager
        CharacterManager manager = new CharacterManager();

        // Membuat data karakter
        Character c1 = new Character("Arjuna", CharacterType.WARRIOR, 5);
        Character c2 = new Character("Merlin", CharacterType.MAGE, 8);
        Character c3 = new Character("Legolas", CharacterType.ARCHER, 6);

        // Menambahkan karakter
        manager.addCharacter(c1);
        manager.addCharacter(c2);
        manager.addCharacter(c3);

        System.out.println("\n[1] DATA KARAKTER");

        for (Character c : manager.getAllCharacters()) {
            System.out.println(c);
        }

        // Menguji jumlah karakter
        System.out.println("\n[2] TOTAL KARAKTER");
        System.out.println("Total: " + manager.getTotalCharacters());

        // Menguji rata-rata level
        System.out.println("\n[3] RATA-RATA LEVEL");
        System.out.println("Average Level: " + manager.getAverageLevel());

        // Menguji pencarian nama
        System.out.println("\n[4] CEK NAMA");
        System.out.println("Arjuna tersedia: " + manager.isNameTaken("Arjuna"));

        // Menguji batas level MAGE
        System.out.println("\n[5] VALIDASI MAGE");

        try {
            Character mage = new Character(
                "Gandalf",
                CharacterType.MAGE,
                61
            );

            System.out.println("Mage berhasil dibuat: " + mage);

        } catch (IllegalArgumentException e) {
            System.out.println("Validasi berhasil: " + e.getMessage());
        }

        // Menguji manager kosong
        System.out.println("\n[6] EMPTY MANAGER");

        CharacterManager emptyManager = new CharacterManager();

        System.out.println(
            "Average empty: " + emptyManager.getAverageLevel()
        );

        System.out.println("\n==================================");
        System.out.println("       MODEL CHECK SELESAI");
        System.out.println("==================================");
    }
}
