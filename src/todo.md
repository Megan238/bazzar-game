TODOs  


----------------------Completed Section----------------------------------  
    1. go through unit tests and make sure they are all still working  
   M4: [-8] Missing unit tests for two cases (but points for honesty!)  
   [-10] Linked-to test for buying a card after an exchange of pebbles seemingly fails to have any pebble exchange.
   These lines seem to create new equations, but then those equations don't seem to be available to the strategy here.
   M5: The unit test "covers a trade request that would put the bank into debt" refers to a test case where the bank
   wouldn't have required number of pebbles for a pebbles trade to occur, it isn't reffering to cards. Couldn't find such test
   case. Well done with other unit tests!
   M6: [- 10]: run3() test for one winning player and cheating player does not test if the cheating player is banned.
   The final assertEquals compares the results of run() to [["good"],["BAD"]].  
    3. make IStrategy use 3 methods after feedback from codewalk  
    6. draw/update the diagrams in readmes for the games milestone  
    4. refactor out testing script methods and make them shorter (Xrules, xturn, etc)  
    8. write logic for burning a card from invisible list for referee after each exchange  
    7. make rulebook check card validity not compare by memory address, override card equals/hashcode    
    2. fix all existing rendering methods  
    5. reduce methods with redundancies (findBestExchanges, etc)   