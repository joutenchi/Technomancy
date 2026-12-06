package theflogat.technomancy.lib.handlers;

import java.util.HashMap;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.passive.EntityVillager;

public final class ExistenceConversion {

    static HashMap<Class<?>, Integer> values = new HashMap<>();

	static {
		values.put(EntityVillager.class, 50);
		values.put(EnumCreatureType.ambient.getCreatureClass(), 5);
		values.put(EnumCreatureType.creature.getCreatureClass(), 5);
		values.put(EnumCreatureType.monster.getCreatureClass(), 1);
	}

    public static int getValue(EntityLivingBase ent) {
        Class<?> c = ent.getClass();
        for (Class<?> b : values.keySet()) {
            if (b.isAssignableFrom(c)) {
                return values.get(b);
            }
        }
        return 1;
    }

	public static int getGem(EntityLivingBase ent) {
		return Math.max(1, getValue(ent)/2);
	}
}
