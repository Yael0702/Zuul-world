import java.util.*;

/**
 * Esta clase representa el juego principal.
 * 
 * Author: Michael Kolling and David J. Barnes
 * Version: 1.0 (February 2002)
 */
public class Game {
    private Parser parser;
    private Room currentRoom;
        
    /**
     * Constructor para objetos de la clase Game.
     */
    public Game() {
        createRooms();
        parser = new Parser();
    }

    /**
     * Crea las habitaciones y las inicializa.
     */
    private void createRooms() {
        // Creación de las habitaciones
        Room outside, theatre, pub, lab, office, bus, gym, subdivision, bicycle, library;
        outside = new Room("outside the main entrance of the university");
        theatre = new Room("in a lecture theatre");
        pub = new Room("in the campus pub");
        lab = new Room("in a computing lab");
        office = new Room("in the computing admin office");
        bus = new Room("Junction before the bus site");
        gym = new Room("Inside the gym");
        subdivision = new Room("Residential neighborhood");
        bicycle = new Room("bicycle station");
        library = new Room("In the heart of the library");

        // Inicialización de las salidas de las habitaciones
        outside.setExits(null, theatre, lab, pub);
        theatre.setExits(null, null, null, outside);
        pub.setExits(null, outside, null, null);
        lab.setExits(outside, office, null, null);
        office.setExits(null, null, null, lab);
        bus.setExits(null, gym, bicycle, subdivision);
        gym.setExits(null, null, null, bus);
        subdivision.setExits(null, bus, null, null);
        bicycle.setExits(bus, library, null, null);
        library.setExits(null, null, null, bicycle);

        currentRoom = outside;  // Comienza el juego fuera
    }

    /**
     * Método principal para jugar.
     */
    public void play() {            
        printWelcome();
                
        boolean finished = false;
        while (!finished) {
            Command command = parser.getCommand();
            finished = processCommand(command);
        }
        System.out.println("Thanks for playing. Goodbye!");
    }

    /**
     * Imprime el mensaje de bienvenida al juego.
     */
    private void printWelcome() {
        System.out.println();
        System.out.println("Welcome to the World of Zuul!");
        System.out.println("Type 'help' if you need help.");
        System.out.println();
        System.out.println("You are " + currentRoom.getDescription());
        System.out.print("Exits: ");
        if (currentRoom.getExit("north") != null)
            System.out.print("north ");
        if (currentRoom.getExit("east") != null)
            System.out.print("east ");
        if (currentRoom.getExit("south") != null)
            System.out.print("south ");
        if (currentRoom.getExit("west") != null)
            System.out.print("west ");
        System.out.println();
    }

    /**
     * Imprime la información de la ubicación actual.
     */
    private void printLocationInfo() {
        System.out.println("You are " + currentRoom.getDescription());
        System.out.print("Exits: ");
        if (currentRoom.getExit("north") != null)
            System.out.print("north ");
        if (currentRoom.getExit("east") != null)
            System.out.print("east ");
        if (currentRoom.getExit("south") != null)
            System.out.print("south ");
        if (currentRoom.getExit("west") != null)
            System.out.print("west ");
        System.out.println();
    }

    /**
     * Procesa el comando introducido por el usuario.
     */
    private boolean processCommand(Command command) {
        boolean wantToQuit = false;

        if (command.isUnknown()) {
            System.out.println("I don't understand that command...");
            return false;
        }

        String commandWord = command.getCommandWord();
        if (commandWord.equals("help"))
            printHelp();
        else if (commandWord.equals("go"))
            goRoom(command);
        else if (commandWord.equals("quit"))
            wantToQuit = quit(command);

        return wantToQuit;
    }

    /**
     * Imprime información de ayuda.
     */
    private void printHelp() {
        System.out.println("Feeling lost? Remember these commands:");
        System.out.println("   go: navigate to a different location");
        System.out.println("   quit: exit the game");
        System.out.println("   help: display this message");
    }

    /**
     * Intenta moverse en una dirección.
     */
    private void goRoom(Command command) {
        if (!command.hasSecondWord()) {
            System.out.println("Go where?");
            return;
        }

        String direction = command.getSecondWord();
        Room nextRoom = currentRoom.getExit(direction);

        if (nextRoom == null)
            System.out.println("There's no way in that direction!");
        else
            currentRoom = nextRoom;

        printLocationInfo();
    }

    /**
     * Procesa el comando "quit".
     */
    private boolean quit(Command command) {
        if (command.hasSecondWord()) {
            System.out.println("Quit what?");
            return false;
        } else
            return true;
    }
}
