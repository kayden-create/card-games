enum Game{
    Poker, Blackjack, Pepper, Sevens, Golf,
            Hearts, BS, Garbage, Solitaire, Peanuts
}
public interface GameMode {
    Game SetGameMode();
    void SetRules();
    void SetCards();
    
    
}
