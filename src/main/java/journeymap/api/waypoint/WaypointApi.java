package journeymap.api.waypoint;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import journeymap.client.JourneymapClient;
import journeymap.client.model.Waypoint;
import journeymap.client.waypoint.WaypointStore;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.Collections;

/**
 * What another mod can read and change in JourneyMap's waypoints. Only call it on the client thread.
 */
@SideOnly(Side.CLIENT)
public final class WaypointApi
{

    private WaypointApi()
    {
    }

    /**
     * @return a read-only live view of every waypoint, or null when the player turned off the waypoint manager.
     */
    @Nullable
    public static Collection<? extends IWaypoint> getAll()
    {
        if (isManagerEnabled())
        {
            return Collections.unmodifiableCollection(WaypointStore.instance().getAll());
        }
        return null;
    }

    /**
     * Whether the waypoints of the current world have been read from disk. Until then {@link #getAll()} is empty.
     */
    public static boolean isLoaded()
    {
        return isManagerEnabled() && WaypointStore.instance().hasLoaded();
    }

    /**
     * Deletes the waypoint, along with its file on disk.
     *
     * @return false when the waypoint manager is turned off or the waypoint does not come from {@link #getAll()}.
     */
    public static boolean remove(IWaypoint waypoint)
    {
        if (isManagerEnabled() && waypoint instanceof Waypoint)
        {
            WaypointStore.instance().remove((Waypoint) waypoint);
            return true;
        } else
        {
            return false;
        }
    }

    private static boolean isManagerEnabled()
    {
        return JourneymapClient.getWaypointProperties().managerEnabled.get();
    }
}
