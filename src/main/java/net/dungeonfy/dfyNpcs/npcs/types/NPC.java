package net.dungeonfy.dfyNpcs.npcs.types;

import net.dungeonfy.dfyNpcs.Main;
import net.dungeonfy.dfyNpcs.npcs.utils.NpcType;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public abstract class NPC {
    protected final Location loc;
    protected final String name;
    protected final String id;
    protected final EntityType entype;
    protected LivingEntity entity;
    protected NpcType type;
    protected final Main plugin;

    public NPC(Main plugin, String name, Location loc, EntityType entype, String id){
        this.name = name;
        this.loc = loc;
        this.entype = entype;
        this.id = id;
        this.plugin =plugin;
    }

    public void spawn(){
        entity = (LivingEntity) loc.getWorld().spawnEntity(loc, entype);
        entity.setCustomName("§6§lNPC" + " §e" + name);
        entity.setCustomNameVisible(true);
        entity.setAI(false);
        entity.setInvulnerable(true);
        entity.setCanPickupItems(false);
        entity.setPersistent(true);
        entity.setCollidable(false);
    }

    public abstract void onInteract(Player p);

    public LivingEntity getEntity() {return entity;}
    public String getName() {return name;}
    public EntityType getEntityType() {return entype;}
    public NpcType getType() {return type;}
    public static void delete(LivingEntity entity){
        entity.damage(entity.getHealth() + 1);
    }



}
