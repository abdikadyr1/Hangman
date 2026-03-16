package hangman;

import java.util.List;
import java.util.Random;

public class Words {

    private Random rand = new Random();
    List<String> words = List.<String>of("abroad",
            "absence", "absolutely", "accident", "accuse",
            "accustom", "ache", "admire", "adventure",
            "advertise", "advice", "afraid", "afternoon",
            "agent", "agriculture", "ahead", "aim",
            "aeroplane", "alike", "alive", "aloud",
            "altogether", "ambition", "amongst", "amuse",
            "anger", "angle", "annoy", "anxiety",
            "apart", "apologize", "applaud", "apple",
            "approve", "arch", "argue", "arrange",
            "arrest", "arrow", "artificial", "ash",
            "ashamed", "aside", "asleep", "astonish",
            "attend", "attract", "audience", "aunt",
            "autumn", "avenue", "avoid", "awake",
            "awkward", "axe", "baby", "bag",
            "baggage", "bake", "balance", "band",
            "barber", "bare", "bargain", "barrel",
            "basin", "basket", "bath", "bay",
            "beak", "beam", "bean", "beard", "beast",
            "beat", "beg", "behave", "bell", "belt",
            "bend", "berry", "bicycle", "bind", "birth",
            "bite", "bitter", "blade", "blame", "bless",
            "blind", "block", "boast", "boil", "bold", "bone",
            "border", "borrow", "bottle", "bottom", "bound",
            "boundary", "bow", "bowl", "brain", "brass",
            "brave", "breakfast", "breath", "bribe",
            "brick", "broad", "brown", "brush", "bucket",
            "bunch", "bundle", "burst", "bury", "bus",
            "bush", "busy", "butter", "button", "cage",
            "cake", "calculate", "calm", "camera", "camp",
            "canal", "cap", "cape", "captain", "card",
            "carriage", "cart", "castle", "cat", "cattle",
            "caution", "cave", "cent", "century", "ceremony",
            "chain", "chair", "chalk", "charm", "cheap",
            "cheat", "check", "cheer", "cheese", "cheque",
            "chest", "chicken", "chimney", "christmas",
            "civilize", "clay", "clerk", "clever", "cliff",
            "climb", "cloth", "cloud", "coal", "coarse",
            "coat", "coffee", "coin", "collar", "collect",
            "colony", "comb", "combine", "comfort", "commerce",
            "committee", "companion", "compete", "complain", "complicated",
            "compose", "confess", "confidence", "confuse",
            "congratulate");
        int randomIndex;
        private String randomWord;

        public String getRandomWord() {
            randomIndex = rand.nextInt(words.size());
            randomWord = words.get(randomIndex);
            return randomWord;
        }




}
