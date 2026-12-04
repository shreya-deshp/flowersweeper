import student.micro.jeroo.*;

//-------------------------------------------------------------------------
/**
 *  Serves as the world where your FlowerSweeper will collect flowers.
 *
 *  @author your name (your-pid)
 *  @version (place the date here, in this format: yyyy.mm.dd)
 */
public class FlowerIsland
    extends FlowerIslandBase
{
    //~ Constructor ...........................................................

    // ----------------------------------------------------------
    /**
     * Initializes a newly created FlowerIslandBase object with
     * flowers in random positions.
     */
    public FlowerIsland()
    {
        super();
    }


    // ----------------------------------------------------------
    /**
     * Initializes a newly created FlowerIslandBase object that
     * is either completely empty or full of flowers.
     * @param full If true, fill the island with flowers, otherwise
     *             leave the island empty.
     */
    public FlowerIsland(boolean full)
    {
        super(full);
    }


    //~ Methods ...............................................................

    // ----------------------------------------------------------
    /**
     * Steps to execute when "Run" is pressed.
     */
    public void myProgram()
    {
        FlowerSweeper rey = new FlowerSweeper();
        this.addObject(rey, 1, 1);
        rey.collectFlowers();
    }
}

