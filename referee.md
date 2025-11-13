
Interface for Game-state

1. void setUp(List<PlayerInfo>, Bank, CardCollection)
2. void getTurnState()
3. void randomPebble()
4. void removePlayer()
5. void exchangeEquations(List<IEquation> equations)
6. void buyCards(List<Cards> equations)
7. boolean gameOver()


At the start of the game, the referee initializes the game state with default values and all the games pieces like equations, cards, and bank, or set up the GameState with existing data about bank, playerInfos also CardCollection
After the setup, the referee calls the Game State to extract the Turn State to give the active player on their turn  
Then the active player returns their first list of exchanges/pebble request to the referee, and the referee will check the rule book if it's valid. If it is valid, then the referee updates the Game State's bank with the correct pebble amount after the exchanges or random pebble request. If the player makes an invalid move, the referee will update the GameState by removing the PlayerInfo from the queue.    
The referee will then extract the new Turn State from the updated Game State for the player to make their second move.  
After the referee checks if the second move it valid again using the RuleBook. If it is valid, the referee will update the GameState by ensuring there are 4 visible cards after the card purchases. If the player makes an invalid move, the referee will update the GameState by removing the PlayerInfo from the queue. The referee will then ask the GameState if the game is over by calling the gameOver() method. If True, the referee will end the game, otherwise the referee will continue on to the next turn.
