package fallingsand;

import java.awt.*;

public class SandLab
{
    //add constants for particle types here
    public static final int EMPTY = 0;
    public static final int METAL = 1;
    public static final int SAND = 2;
    public static final int WATER = 3;
    public static final int GAS = 4;
    public static final int WOOD = 5;

    //do not add any more fields
    private int[][] grid;
    private SandDisplay display;
    public static final int ROWS = 120;
    public static final int COLUMNS = 80;

    public static void main(String[] args)
    {
        SandLab lab = new SandLab(ROWS, COLUMNS);
        lab.run();
    }

    public SandLab(int numRows, int numCols)
    {
        String[] names;
        names = new String[6];
        names[EMPTY] = "Empty";
        names[METAL] = "Metal";
        names[SAND] = "Sand";
        names[WATER] = "Water";
        names[GAS] = "Gas";
        names[WOOD] = "Wood";
       
       
        grid = new int[ROWS][COLUMNS];
       
        display = new SandDisplay("Falling Sand", numRows, numCols, names);
        
    }

    //called when the user clicks on a location using the given tool
    private void locationClicked(int row, int col, int tool)
    {
        grid[row][col] = tool;
    }

    //copies each element of grid into the display
    public void updateDisplay()
    {
        Color empty = new Color(0, 0, 0);
        Color metal= Color.GRAY;
        Color sand = Color.YELLOW;
        Color water = Color.BLUE;
        Color gas = Color.WHITE;
        Color wood = Color.orange;

        for (int row = 0; row < ROWS; row++)
        {
            for (int column = 0; column < COLUMNS; column++)
            {
                if (grid[row][column] == EMPTY)
                {
                    display.setColor(row, column, empty);
                }
                else if (grid[row][column] == METAL)
                {
            display.setColor(row, column, metal);
        }
                      else if (grid[row][column] == SAND)
                {
            display.setColor(row, column, sand);
        }
                      else if (grid[row][column] == WATER)
                {
            display.setColor(row, column, water);
        }
                      else if (grid[row][column] == GAS)
                {
            display.setColor(row, column, gas);
        }
                      else if (grid[row][column] == WOOD)
                {
            display.setColor(row, column, wood);
        }
    }
        }
    }

public void step() {
    // Select a random particle in the grid
    int row = (int)(Math.random() * ROWS);
    int column = (int)(Math.random() * COLUMNS);

    if (row < ROWS - 1 && (grid[row][column] == SAND || grid[row][column] == WATER) && grid[row + 1][column] == EMPTY) {
        // Move SAND or WATER to the cell below only if the location below is empty or if the location below is water
        grid[row + 1][column] = grid[row][column];
        
        // Set the previous location to EMPTY
        grid[row][column] = EMPTY;
    } else if (grid[row][column] == WATER) {
        // Choose a random direction: 0 for down, 1 for left, 2 for right
        int direction = (int)(Math.random() * 3);

        if (direction == 0 && row < ROWS - 1 && grid[row + 1][column] == EMPTY) {
            // Move WATER down if the location below is empty
            grid[row + 1][column] = WATER;
            
            // Set the previous location to EMPTY
            grid[row][column] = EMPTY;
        } else if (direction == 1 && column > 0 && grid[row][column - 1] == EMPTY) {
            // Move WATER left if the location to the left is empty
            grid[row][column - 1] = WATER;
            
            // Set the previous location to EMPTY
            grid[row][column] = EMPTY;
        } else if (direction == 2 && column < COLUMNS - 1 && grid[row][column + 1] == EMPTY) {
            // Move WATER right if the location to the right is empty
            grid[row][column + 1] = WATER;
            
            // Set the previous location to EMPTY
            grid[row][column] = EMPTY;
        }
    } else if (grid[row][column] == GAS) {
        // Gas rises to the top through empty spaces without erasing other particles
        for (int i = row; i > 0; i--) {
            if (grid[i - 1][column] == EMPTY) {
                grid[i - 1][column] = GAS;
                grid[row][column] = EMPTY;
                break;
            }
        }
    } else if (grid[row][column] == WOOD) {
        // Adjust the wood so that it falls down through empty spaces to the bottom or gets on top of a metal
        if (row < ROWS - 1 && (grid[row + 1][column] == EMPTY || grid[row + 1][column] == METAL)) {
            grid[row + 1][column] = WOOD;
            grid[row][column] = EMPTY;
        } else if (row < ROWS - 1 && grid[row + 1][column] == GAS) {
            // Wood floats on gas
            grid[row + 1][column] = WOOD;
            grid[row][column] = EMPTY;
        } else if (row > 0 && grid[row - 1][column] == GAS) {
            // Wood falls through gas
            grid[row - 1][column] = WOOD;
            grid[row][column] = EMPTY;
        }
    }
}

    //do not modify
    public void run()
    {
        while (true)
        {
            for (int i = 0; i < display.getSpeed(); i++)
            {
                step();
            }

            updateDisplay();
            display.repaint();
            display.pause(1);  //wait for redrawing and for mouse
            int[] mouseLoc = display.getMouseLocation();

            if (mouseLoc != null)  //test if mouse clicked
            {
                locationClicked(mouseLoc[0], mouseLoc[1], display.getTool());
            }
        }
    }
}


