public class Main {
    public static void main(String[] args) {

        Leonard leonard = new Leonard();
        NoteManager notes = new NoteManager();

        // ===== Recuerdo 1 =====
        leonard.setMemory("Hecho 6: La matricula del culpable es: SG13 7IU");
        System.out.println("Memoria actual: " + leonard.getMemory());
        notes.addNote(leonard.saveMemory());

        // Pierde la memoria
        leonard.setMemory("No recuerdo nada...");
        System.out.println("Memoria perdida: " + leonard.getMemory());

        // Recupera memoria
        leonard.restoreMemory(notes.getNote(0));
        System.out.println("Memoria restaurada: " + leonard.getMemory());

        System.out.println("------------");

        // ===== Recuerdo 2 =====
        leonard.setMemory("El culpable es John G");
        System.out.println("Nueva memoria: " + leonard.getMemory());
        notes.addNote(leonard.saveMemory());

        // Pierde la memoria otra vez
        leonard.setMemory("No recuerdo nada...");
        System.out.println("Memoria perdida: " + leonard.getMemory());

        // Recupera memoria
        leonard.restoreMemory(notes.getNote(1));
        System.out.println("Memoria restaurada: " + leonard.getMemory());

        System.out.println("------------");

        // ===== Recuerdo 3 =====
        leonard.setMemory("Matar a John G. El mató a tu esposa");
        System.out.println("Nueva memoria: " + leonard.getMemory());
        notes.addNote(leonard.saveMemory());

        // Pierde memoria otra vez
        leonard.setMemory("No recuerdo nada...");
        System.out.println("Memoria perdida: " + leonard.getMemory());

        // Recupera memoria final
        leonard.restoreMemory(notes.getNote(2));
        System.out.println("Memoria restaurada: " + leonard.getMemory());
    }
}
