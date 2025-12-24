package net.dungeonfy.dfyNpcs.listeners;

import net.dungeonfy.dfyNpcs.npcs.types.NPC;
import net.dungeonfy.dfyNpcs.npcs.utils.NpcManager;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.inventory.EquipmentSlot;

public class NpcInteractEvent implements Listener {

    @EventHandler
    public void onInteract(PlayerInteractEntityEvent e){
        Player p = e.getPlayer();
        Entity clicked = e.getRightClicked();

        if (e.getHand() != EquipmentSlot.HAND) {return;}

        for (NPC n : NpcManager.getNpcMap().values()) {
            if (n.getEntity().getUniqueId().equals(clicked.getUniqueId())) {
                e.setCancelled(true);
                n.onInteract(p);
            }
        }
    }
}
