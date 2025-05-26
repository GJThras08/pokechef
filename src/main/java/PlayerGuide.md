(23 pts) Game Overview
Create a requirements doc by describing the key ideas behind your game. For each section, write a few sentences with enough detail that it is clear to another person (TA and Prof) how the game works.
    
    Title
        -Poke Chef
    
    Game theme/story including character motivations
        -You are tasked with feeding the village for a special festival event. You need to find the proper ingredients to make the appetizer, entrée, and dessert for the festival.
    
    Perspective (top-down or side-scrolling)
        -Top-down

    Player actions: What can the player do? (e.g., move, collect, attack, use items)
        - The player can move around in all directions. The player can fight the enemy(the ingrdients) with a chef knife. 
        - The player can collect the enemy once it's defeated and collect health potions if injured by the enemy.

    Enemy behavior: How do enemies move or act?
        -The enemy walks around until you get close, then starts shooting projectiles once you are within a certain radius.
        -The more difficult the enemy, the larger their attack radius is.

    Gameplay loop: What happens during gameplay, and what core actions repeat?
        -The general fighting mechanic and goal of having to collect specific ingredients.

    Level progression:
    How does a level end?
        -Once you’ve collected all ingredients for the desired appetizer, the level progresses to the entrée, then the dessert.

    How are levels different from one another?
        -Different ingredients and quantity of ingredients to collect differ from level to level. With each progressing level, the difficulty also increases.

    Game structure: Is there a win condition (must be reachable for grading) or is gameplay endless?
        -Once you collect all the ingredients for all the recipes, the game ends.


(27 pts) Game Assets Inventory
Create a catalog of game elements. These may be referred to as Pieces (as in pieces on a board), Assets, or Elements interchangeably. You will need to create the following:

    Player character - This is the character that the player controls.
        - Pick Main Character based off of Gio or Zara

    Enemies should be visually distinct from each other and should vary in either movement and/or collision consequences.
        Enemy - Easy
            Appetizer ingredients
        Enemy - Medium
            Entree ingredients
        Enemy - Hard
            Dessert ingredients

    Obstacle - Takes up a space on the grid and cannot be interacted with (e.g., boulder, wall).
        - Trees, rocks, snowy trees, pits of fire, fire rocks

    Positive Buff 1 - A collectible item that modifies the player character in some positive way.
        - Health Potion
    Negative Buff - A collectible item that modifies the player character in some negative way.
        - Slow Potion

    Treasure - A collectible item that increases the score.
        - The Ingredients

    Exit - An asset that ends the level when reached (e.g., door, castle).
        - Collect all the ingredients

    (BONUS) Dealer’s choice - New NPC, portals, key to the exit, etc. If you propose a bonus but do not implement it, you won’t be penalized, but neither will you get credit for half implementations. Extra credit will be awarded based on the complexity of the final result.
        - There is a secret portal to a hidden level which gives the player access to one secret recipe level.

For each, provide:
A name and short description of how it fits into the game’s theme.
A visual asset (feel free to use generative AI or create your own).
All assets must be square aspect ratio (1:1).
Describe play interaction including movement behavior and if collisions are possible with another asset, what happens.

    Recipes
        - (Easy - 2 Ingredients) Appetizer: Salad(Contains: Lettuce and Tomatoes) - Forest Location
        - (Medium - 3 Ingredients) Entree: Burger(Contains: Buns, Beef, Lettuce) - Snowy Mountain Location
        - (Difficult - 4 Ingredients) Dessert: Cinnamon Rolls(Contains: Flour, Eggs, Cinnamon, Sugar) - Fire Dungeon Location

    Locations and Obstacles
        - Forest: Trees and Rocks
        - Snowy Mountain: Snowy trees and rocks
        - Fire Dungeon: Pits of Fire and Fire Rocks
    
    List of all assets:
        Character 1 - Gio
            - One choice for the main playable character
            - Able to move in all directions and can attack enemies
        Character 2 - Zara
            - One choice for the main playable character
            - Able to move in all directions and can attack enemies
        Salad 
            - Final Collectable Item for the appetizer level after getting all the required ingredients.
        Lettuce
            - Easy enemy with a short radius for attack that is a required ingredient for the salad appetizer.
            - Moves in a random direction and can deal damage to the main character.
            - Has very little health.
        Tomato
            - Easy enemy with a short radius for attack that is a required ingredient for the salad appetizer.
            - Moves in a random direction and can deal damage to the main character.
            - Has very little health.

        Burger
            - Final Collectable Item for the entrée level after getting all the required ingredients.
        Buns
            - Medium difficulty enemy with a medium radius for attack that is a required ingredient for the burger entrée.
            - Moves in a random direction and can deal damage to the main character.
            - Has very a medium amount of health.
        Beef
            - Medium difficulty enemy with a medium radius for attack that is a required ingredient for the burger entrée.
            - Moves in a random direction and can deal damage to the main character.
            - Has very a medium amount of health.
        Lettuce
            - Medium difficulty enemy with a medium radius for attack that is a required ingredient for the burger entrée.
            - Moves in a random direction and can deal damage to the main character.
            - Has very a medium amount of health.

        Cinnamon roll
            - Final Collectable Item for the dessert level after getting all the required ingredients.
        Flour
            - Hard difficulty enemy with a large radius for attack that is a required ingredient for the cinnamon roll dessert.
            - Moves in a random direction and can deal damage to the main character.
            - Has a large amount of health.
        Eggs
            - Hard difficulty enemy with a large radius for attack that is a required ingredient for the cinnamon roll dessert.
            - Moves in a random direction and can deal damage to the main character.
            - Has a large amount of health.
        Cinnamon
            - Hard difficulty enemy with a large radius for attack that is a required ingredient for the cinnamon roll dessert.
            - Moves in a random direction and can deal damage to the main character.
            - Has a large amount of health.
        Sugar
            - Hard difficulty enemy with a large radius for attack that is a required ingredient for the cinnamon roll dessert.
            - Moves in a random direction and can deal damage to the main character.
            - Has a large amount of health.

        Health potion
            - Collectible item that gives the main playable character extra health.
        Slow potion
            - Collectible item that slows the movement speed of the main playable character.



