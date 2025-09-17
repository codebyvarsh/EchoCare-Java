import java.util.Scanner;

public class EchoCare {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("🎙️ Welcome to EchoCare!");
        System.out.println("How are you feeling today?");
        System.out.print("Type your mood (e.g., stressed, sad, anxious, happy): ");
        String mood = scanner.nextLine().toLowerCase();

        System.out.println("\n💬 EchoCare Response:");

        if (mood.contains("stressed")) {
            System.out.println("Let’s take a deep breath together. Inhale... Exhale... You’ve got this.");
        } else if (mood.contains("sad")) {
            System.out.println("It’s okay to feel low. You’re not alone, and better days are coming.");
        } else if (mood.contains("anxious")) {
            System.out.println("Try this: 4-7-8 breathing. Inhale for 4, hold for 7, exhale for 8.");
        } else if (mood.contains("happy")) {
            System.out.println("That’s amazing! Celebrate your joy and share it with someone today.");
        } else {
            System.out.println("Thanks for sharing. EchoCare is here whenever you need a moment of calm.");
        }

        scanner.close();
    }
}
