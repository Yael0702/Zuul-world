/*
 * Class Room - a room in an adventure game.
 *
 * This class is part of the "World of Zuul" application. 
 * "World of Zuul" is a very simple, text based adventure game.  
 *
 * @author  Michael Kolling and David J. Barnes
 * @version 1.0 (February 2002)
 */

public class Room {
    private String description;
    private Room northExit;
    private Room southExit;
    private Room eastExit;
    private Room westExit;
    private Room aboveExit;
    private Room belowExit;
    private Room leftExit;
    private Room rightExit;

    /**
     * Create a room described "description". Initially, it has
     * no exits. "description" is something like "a kitchen" or
     * "an open court yard".
     */
    public Room(String description) {
        this.description = description;
    }

    /**
     * Define the exits of this room.  Every direction either leads
     * to another room or is null (no exit there).
     */
    public Room getExit(String direction) {
        direction = direction.toLowerCase(); // Convert direction to lowercase for case insensitivity
        if (direction.equals("north"))
            return northExit;
        if (direction.equals("east"))
            return eastExit;
        if (direction.equals("south"))
            return southExit;
        if (direction.equals("west"))
            return westExit;
        if (direction.equals("above"))
            return aboveExit;
        if (direction.equals("below"))
            return belowExit;
        if (direction.equals("left"))
            return leftExit;
        if (direction.equals("reght"))
            return rightExit;
        return null; // Handle the case where direction doesn't match any known exits
    }

    public void setExits(Room north, Room east, Room south, Room west, Room above, Room below, Room left, Room right) {
        if (north != null)
            northExit = north;
        if (east != null)
            eastExit = east;
        if (south != null)
            southExit = south;
        if (west != null)
            westExit = west;
        if (above != null)
            aboveExit = above;
        if (below != null)
            belowExit = below;
        if (left != null)
            leftExit = left;
        if (right != null)
            rightExit = right;
    }

    /**
     * Return the description of the room (the one that was defined
     * in the constructor).
     */
    public String getDescription() {
        return description;
    }
}
