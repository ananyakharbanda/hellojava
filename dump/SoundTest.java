
class Sound {}
class AnimalSound extends Sound {}
class BackgroundNoise extends Sound {}
class Bark extends AnimalSound {}

interface Audible {
    AnimalSound makeSound();
}
    
class SoundTest {
    public static void main(String[] args) {
        // AnimalSound as1 = new Bark();
        // AnimalSound as2 = (AnimalSound) new Bark();
        Audible a1 = (Audible) new AnimalSound();
        // Audible a2 = (Audible) new BackgroundNoise();
        // BackgroundNoise bgn = (BackgroundNoise) new Bark();
    }
}
