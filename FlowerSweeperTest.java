import student.micro.*;
import student.micro.jeroo.*;
import static student.micro.jeroo.Assertions.*;
import static student.micro.jeroo.CompassDirection.*;
import static student.micro.jeroo.RelativeDirection.*;
import static org.assertj.core.api.Assertions.*;
// -------------------------------------------------------------------------
/**
 *  Testing Jeroo actions
 *  Virginia Tech Honor Code Pledge:
 * 
 *  As a Hokie, I will conduct myself with honor and integrity at all times.
 *  I will not lie, cheat, or steal, nor will I accept the actions of those
 *  who do
 *  
 *  @author Shreya Deshpande (shreyad@vt.edu)
 *  @version (2026.09.15)
 */
public class FlowerSweeperTest
    extends TestCase
{
    //~ Fields ................................................................

    // ----------------------------------------------------------
    /**
     * Test that a fresh FlowerSweeper begins facing East with 0 flowers.
     */
    public void testInitialState()
    {
        // 1. Set Up locally: fresh empty island and sweeper
        FlowerIsland island = new FlowerIsland(false);
        FlowerSweeper sweeper = new FlowerSweeper();
        island.addObject(sweeper, 1, 1);

        // 2. Check Result
        assertThat(sweeper)
        .isAt(1, 1)
        .isFacing(EAST)
        .hasNoFlowers();
    }
    // ----------------------------------------------------------
    /**
     * Test that sweeping a clear first row moves the Jeroo from (1, 1) to (10, 1).
     */
    public void testSweepFirstRow()
    {
        // 1. Set Up: fresh deterministic empty island and sweeper
        FlowerIsland island = new FlowerIsland(false);
        FlowerSweeper sweeper = new FlowerSweeper();
        island.addObject(sweeper, 1, 1);

        // 2. Take Action: execute the initial row sweep
        sweeper.sweepRow();

        // 3. Check Result: assert ending coordinates and direction
        assertThat(sweeper)
        .isAt(10, 1)
        .isFacing(EAST);
    }

    public void testSweepRowEmpty()
    {
        // 1. Set Up: fresh empty island with sweeper at (1, 1)
        FlowerIsland island = new FlowerIsland(false);
        FlowerSweeper sweeper = new FlowerSweeper();
        island.addObject(sweeper, 1, 1);

        // 2. Take Action: sweep the empty row
        sweeper.sweepRow();

        // 3. Check: should reach (10, 1) with 0 flowers
        assertThat(sweeper)
        .isAt(10, 1)
        .isFacing(EAST)
        .hasNoFlowers();
    }

    public void testSweepRowWithFlowers()
    {
        // 1. Set Up: empty island, place flowers at specific cells
        FlowerIsland island = new FlowerIsland(false);
        FlowerSweeper sweeper = new FlowerSweeper();
        island.addObject(sweeper, 1, 1);
        island.addObject(new Flower(), 3, 1);
        island.addObject(new Flower(), 7, 1);

        // 2. Take Action
        sweeper.sweepRow();

        // 3. Check: sweeper holds 2 flowers, island is cleared
        assertThat(sweeper)
        .isAt(10, 1)
        .isFacing(EAST)
        .hasFlowerCount(2);
        assertThat(island)
        .hasNoFlowerAt(3, 1)
        .hasNoFlowerAt(7, 1);
    }

    public void testSweepRowWestbound()
    {
        // 1. Set Up: place at (10, 2), turn West, add flower at (5, 2)
        FlowerIsland island = new FlowerIsland(false);
        FlowerSweeper sweeper = new FlowerSweeper();
        island.addObject(sweeper, 10, 2);
        sweeper.turn(RIGHT);
        sweeper.turn(RIGHT); // now facing West
        island.addObject(new Flower(), 5, 2);

        // 2. Take Action: sweep westward
        sweeper.sweepRow();

        // 3. Check: reaches (1, 2) facing West, picked 1 flower
        assertThat(sweeper)
        .isAt(1, 2)
        .isFacing(WEST)
        .hasFlowerCount(1);
        assertThat(island)
        .hasNoFlowerAt(5, 2);
    }

    public void testTurnEast()
    {
        FlowerIsland island = new FlowerIsland(false);
        FlowerSweeper sweeper = new FlowerSweeper();
        island.addObject(sweeper, 1, 1);

        sweeper.turnEast();

        assertThat(sweeper)
        .isAt(2, 1)
        .isFacing(WEST);
    }

    public void testTurnEastAgainstWater()
    {
        FlowerIsland island = new FlowerIsland(false);
        FlowerSweeper sweeper = new FlowerSweeper();
        island.addObject(sweeper, 10, 1);

        sweeper.turnEast();

        assertThat(sweeper)
        .isAt(10, 1)
        .isFacing(WEST);
    }

    public void testTurnWest()
    {
        FlowerIsland island = new FlowerIsland(false);
        FlowerSweeper sweeper = new FlowerSweeper();
        island.addObject(sweeper, 10, 2);

        sweeper.turn(RIGHT);
        sweeper.turn(RIGHT); // face West

        sweeper.turnWest();

        assertThat(sweeper)
        .isAt(9, 2)
        .isFacing(EAST);
    }

    public void testTurnWestAgainstWater()
    {
        FlowerIsland island = new FlowerIsland(false);
        FlowerSweeper sweeper = new FlowerSweeper();
        island.addObject(sweeper, 1, 2);

        sweeper.turn(RIGHT);
        sweeper.turn(RIGHT); // face West

        sweeper.turnWest();

        assertThat(sweeper)
        .isAt(1, 2)
        .isFacing(EAST);
    }
}