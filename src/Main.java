public class Main {
    public static void main(String[] args) {
        WordMatch w = new WordMatch("mississippi");
        System.out.println(w.scoreGuess("i"));
        System.out.println(w.scoreGuess("iss"));
        System.out.println(w.scoreGuess("issipp"));
        System.out.println(w.scoreGuess("mississippi"));

        System.out.println();

        WordMatch e = new WordMatch("aaaabb");
        System.out.println(e.scoreGuess("a"));
        System.out.println(e.scoreGuess("aa"));
        System.out.println(e.scoreGuess("aaa"));
        System.out.println(e.scoreGuess("aabb"));
        System.out.println(e.scoreGuess("c"));

        System.out.println();

        WordMatch game = new WordMatch("concatenation");
        System.out.println(game.scoreGuess("ten"));
        System.out.println(game.scoreGuess("nation"));
        System.out.println(game.findBetterGuess("ten", "nation"));
        System.out.println(game.scoreGuess("con"));
        System.out.println(game.scoreGuess("cat"));
        System.out.println(game.findBetterGuess("con", "cat"));

    }
}