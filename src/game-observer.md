
Game observer record every interaction between player and referee, including sequence of exchange, 
draw pebble, card purchases. This includes whether a player gets banned and the reason. The referee will constantly be updating the game observer logs with the most recent moves. 
Also, game observer need to record the result of the game. These should all be in order

There will be a view component that will display the game observer, the only interaction between a person with observer 
class is, a person can view the logs. We would need some sort of class that the referee can write to, and then the view would take in the class to display for a specific person.

Observer :
write(Json)
display()



