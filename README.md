# EC327 Final Project - Group 7 - BurgerBash
---

## Summary
### Project type - Animated Game
Animated Android Game App "Burger Bash"

### TL;DR 
Control a chef flipping food at descending hungry children, aiming to feed them before they reach the bottom!

### Description
Burger Bash is an Android Studio app project that combines custom game mechanics, object-oriented programming,
and a seamless user interface to create an exciting arcade-style experience. Built with Java and select C++ calculation,
the app utilizes an abstract GameObject class to define core behaviors like movement, collision detection, and rendering.
A GameView class allows for dynamic canvas-based drawing with extended subclasses for specialized objects such as a player-controlled chef,
food projectiles, and enemy children. The class utilizes a Handler for maintaining a consistent frame rate
(initially 60, but lowered to optimize performance). Bitmap images are scaled and managed for optimized rendering,
while game logic updates objects iteratively to handle events. Sound Effects, high scores, and other traditional components
of retro arcade-based games have also been added!

## Authors
### Group members

GabrielMalek - gmalek@bu.edu

JillianSpears - jmaries@bu.edu

MatthewWatkins - mwatk@bu.edu

MelindaTran - meltran@bu.edu

JonathanCrawford - jcraw@bu.edu

ElliotAlbright - alright@bu.edu

IoannisKontothanassis - alexiosk@bu.edu

### Roles

The group role table has remained unchanged, as all members contributed equitably to the project. Each member actively participated in coding specific classes, methods, and backend Java logic, while also collaborating on the UI and front-end interaction to ensure a seamless user experience. Additionally, individual members took ownership of various components of the game, including:

- Managing timeline                                                                             
    - MelindaTran, GabrielMalek
- Designing a chef that operates based on user-control                                          
    - IoannisKontothanassis
- Designing GameObject Class and methods
    - ElliotAlbright
- Developing enemies that move at different speeds depending on type of enemy                   
    - MatthewWatkins, MelindaTran
- Designing projectiles that move at different speeds and contain different damage levels        
    - JonathanCrawford, GabrielMalek
- Integrating projectiles and enemies so they damage each other
    - ElliotAlbright
- Implementing game mechanics such as start game functionality, buttons, and layout             
    - MelindaTran, GabrielMalek, JillianSpears
- Creating original artwork
    - GabrielMalek, JillianSpears
- Developing the information and rules page
    - MelindaTran
- Setting up difficulty levels
    - ElliotAlbright, MatthewWatkins
- Integrating phone movement as a game control mechanic
    - MatthewWatkins
- Implementing a system for tracking the score
    - MatthewWatkins
- Implemented option to alter art in game
    - MatthewWatkins
- Implementing c++ function calculations
    - IoannisKontothanassis
- Testing and debugging issues during integration      
    - All                                                 
- Documenting code 
    - All                                                                                        

These contributions showcase the diverse and balanced efforts of the team toward creating a cohesive and engaging game.

|Name                 | Front End 1    | Front End 2 | Back End 1 | Back End 2 | Documenter | Tester    | Total |
| ------------------- | -------------- | ----------- | ---------- | ---------- | ---------- | --------- | ----- | 
|ElliotAlbright       |14.28571429     |14.28571429  |14.28571429 |14.28571429 |14.28571429 |14.28571429|   100 |
|JillianSpears        |14.28571429     |14.28571429  |14.28571429 |14.28571429 |14.28571429 |14.28571429|   100 |
|IoannisKontothanassis|14.28571429     |14.28571429  |14.28571429 |14.28571429 |14.28571429 |14.28571429|   100 |
|MatthewWatkins       |14.28571429     |14.28571429  |14.28571429 |14.28571429 |14.28571429 |14.28571429|   100 |
|MelindaTran          |14.28571429     |14.28571429  |14.28571429 |14.28571429 |14.28571429 |14.28571429|   100 |
|GabrielMalek         |14.28571429     |14.28571429  |14.28571429 |14.28571429 |14.28571429 |14.28571429|   100 |
|JonathanCrawford     |14.28571429     |14.28571429  |14.28571429 |14.28571429 |14.28571429 |14.28571429|   100 |
|total                |     100        |     100     |     100    |     100    |     100    |     100   |       |

---
## Accomplishments

### Minimum requirements
#### Completed

Moving graphical pieces - player, enemies, & food projectiles meet this requirement.

User control of moving pieces - player & food projectiles meet this requirement.

Score that changes based on satisfied requirements - User score goes up as children are fed,
different children provide different amounts of points.

Simple GUI - Inspired by space invaders a minimalist arcade design & clear button instructions satisfy this requirement. We used an 8-bit program online to design our characters and projectiles.

Clear rule documentation - the "info" option in-game provides this information and satisfies this requirement.

No internet dependency - local emulators run the app without dependencies on internet connection.

Intellectual property - no violations of existing copyright, trademark, patent, trade secrets - all work is
original or royalty free.

### Possible features
#### Completed

[10%] Phone movement interaction - tilting the phone allows the user to interact with the game enemies,
satisfying this requirement.

[10%] High-score list - a local high score list is tracked as the user plays the game and closes/ opens the app,
satisfying this requirement.

[10%] Rule tweaks - The user can select an easy, medium, or hard mode, directly setting the
enemy speeds and meeting this requirement.

[10%] Sound effects - sound effects are played when the user fires a projectile, feeds a child once,
and 'defeats' a child, satisfying this requirement.


#### Partially completed

[10%] (initially), [8%] Allows the user to modify colors on screen to be inverted however that is the only major option changed

[20%] (initially), [10%] (implemented) Lower-level language calculations - multiple back-end calculations like
contact detection are implemented in C++, meeting this requirement.

---
## Execution

### Project source

To access our source code go to the BurgerBash project and follow this path: app/src/main. 
From main you can access either our **Front End**, **Back End**, or **C++ calculations**

**Front End:**
Use this link: https://agile.bu.edu/gitlab/ec327/projects/group7project/-/tree/code/BurgerBash/app/src/main/res
Or follow this path app/src/main/res to access our layout, all images (pngs and drawables), and sounds. This folder contains activity_main.xml which is what the user will interact with while playing our game. 

**Back End:**

Follow this path: java/com/example/burgerbash
Or use this link: https://agile.bu.edu/gitlab/ec327/projects/group7project/-/tree/code/BurgerBash/app/src/main/java/com/example/burgerbash 
This path contains the individual code files for characters, projectiles, MainActivity, GameView, and GameObject. 
GameObject contains the entities in the game world, such as characters, foods, projectiles, or any interactable object.
MainActivity manages the lifecycle of the game, user input, and high-level flow.

1. MainActivity sets up the GameView, which acts as the canvas for rendering the game.
2. The GameView contains and manages multiple GameObjects, such as children and hamburgers.
3. GameObjects interact with each other (e.g., collision detection between a hamburger and a child).
4. MainActivity oversees the entire game lifecycle and ensures the game runs smoothly.

**C++ Calculations**
Some of our project uses C++ to run certain functions. The files for this code can be found here:https://agile.bu.edu/gitlab/ec327/projects/group7project/-/tree/code/BurgerBash/app/src/main/cpp 

### Installation

TO INSTALL AND RUN ON LAB MACHINES:

1. If Android Studio has not been set up for the user on the Linux lab machines, set up the IDE by navigating to :

https://docs.google.com/presentation/d/1F7kcaVvIyfCbrotuaUEwZMLCOuRMOlDT-7l-auS9tTg/edit?usp=sharing

2. Go to "Group 7" repository on GitHub and navigate to "code" branch.

3. Click the blue "Code" dropdown menu, download the source code as a .zip file, and locate the file in your "Downloads."

4. Right-click the .zip and extract the files to your desired local repository.

5. Open the project in Android Studio. Select an emulator in Android Studio and run the app on the emulator!

### Usage

The app opens with a start screen. From there, you can play an easy, medium, or hard version of the game- implementing a
different cooldown time for the three food projectiles at each difficulty. When the game has started, move the chef left and right using the arrows at the bottom of the screen, and fire different foods using the clearly labelled buttons. Different
children have different amounts of "health," and give different amounts of points for being fed. A wave/level system alters
the spawn rate of different types of children as the game progresses. If a child gets past the chef, you are returned to the start screen. You can also implement tilt controls, moving the chef with left/rightward tilts of the device.

---
## Miscellaneous
### Extra Features

A dynamic health & damage system should be highlighted - different food types fit different strategies, as the faster
moving foods and children have higher damage/health values.

### Challenges

Night mode/ sprite color change implementations were considered and attempted- a filter was created
to dim the colors of each sprite, but the screen became completely covered in the filter.

### Supporting material

Link to Canva presentation: 

https://www.canva.com/design/DAGYSw18Rc0/uWzjinjyDDuGFpmFykncoQ/view?utm_content=DAGYSw18Rc0&utm_campaign=designshare&utm_medium=link&utm_source=editor

### Release

We are comfortable with our project being available to the broader public.

