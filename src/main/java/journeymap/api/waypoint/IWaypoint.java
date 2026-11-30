package journeymap.api.waypoint;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

/**
 * A waypoint stored by JourneyMap, read-only. Get them from {@link WaypointApi#getAll()}.
 */
@SideOnly(Side.CLIENT)
public interface IWaypoint
{

    String getName();

    /**
     * Divided by 8 while the player is in the Nether. Needs a player in the world.
     */
    int getX();

    int getY();

    /**
     * Divided by 8 while the player is in the Nether. Needs a player in the world.
     */
    int getZ();

    /**
     * True for the dimensions the waypoint is in
     */
    boolean isInDimension(int dimId);

    boolean isDeathPoint();

    /**
     * When JourneyMap created the waypoint, in epoch milliseconds, or 0 or less when unknown, like for waypoints saved
     * by older versions. A deathpoint is created once the client player is flagged as dead, about 20 ticks after death.
     */
    long getCreationTime();
}
