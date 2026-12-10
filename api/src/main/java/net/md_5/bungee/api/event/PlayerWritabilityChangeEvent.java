package net.md_5.bungee.api.event;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.Event;

/**
 * Called when the writability state of a {@link ProxiedPlayer}'s upstream
 * channel changes.
 *
 * VimeWorld feature.
 */
@Data
@ToString(callSuper = false)
@EqualsAndHashCode(callSuper = false)
public class PlayerWritabilityChangeEvent extends Event
{

    /**
     * Player whose channel writability changed.
     */
    private final ProxiedPlayer player;
    /**
     * New writability state of the player's channel.
     */
    private final boolean writable;
}
