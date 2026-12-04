
import student.micro.jeroo.*;
//-------------------------------------------------------------------------
/**
 *  Make Jeroo move across map
 *  Virginia Tech Honor Code Pledge:
 * 
 *  As a Hokie, I will conduct myself with honor and integrity at all times.
 *  I will not lie, cheat, or steal, nor will I accept the actions of those
 *  who do.
 *  @author Shreya Deshpande (shreyad@vt.edu)
 *  @version (2026.09.15)
 */
public class FlowerSweeper
    extends Jeroo
{
    //~ Fields ................................................................

    //~ Constructor ...........................................................
    // ----------------------------------------------------------
    /**
     * Initializes a newly created FlowerSweeper object.
     */
    public FlowerSweeper()
    {
        super();
    }

    //~ Methods ...............................................................
    public void collectFlowers()
    {
        // To be implemented incrementally
        this.sweepRow();
        while (!this.seesWater(RIGHT))
        {
            this.turnEast();
            this.sweepRow();
            
            if(!this.seesWater(RIGHT))
            {
                this.turnWest();
                this.sweepRow();
            }
        }
    }

    public void sweepRow()
    {
        while (!this.seesWater(AHEAD))
        {
            this.pickFlowerIfPresent();
        }
        if (this.seesFlower(HERE))
        {
            this.pick();
        }
    }

    public void turnEast()
    {
        this.turn(RIGHT);
        if (!this.seesWater(AHEAD))
        {
            this.hop();
        }
        this.pick();
        this.turn(RIGHT);
    }      

    public void turnWest()
    {
        this.turn(LEFT);
        if (!this.seesWater(AHEAD))
        {this.hop();
        }
        this.pick();
        this.turn(LEFT);
    }

    public void pickFlowerIfPresent()
    {
        if (this.seesFlower(HERE))
        {
            this.pick();
        }
        if (!this.seesWater(AHEAD))
        {
           this.hop();
        }
    }
}