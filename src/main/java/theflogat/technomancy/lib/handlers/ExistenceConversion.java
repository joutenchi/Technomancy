package theflogat.technomancy.lib.handlers;

import java.util.HashMap;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.passive.EntityVillager;

public final class ExistenceConversion {

	static HashMap<Class<? extends EntityLiving>, Integer> values = new HashMap<Class<? extends EntityLiving>, Integer>();

	static {
		values.put(EntityVillager.class, 50);
		values.put(EnumCreatureType.ambient.getCreatureClass(), 5);
		values.put(EnumCreatureType.creature.getCreatureClass(), 5);
		values.put(EnumCreatureType.monster.getCreatureClass(), 1);
	}

	public static int getValue(EntityLiving ent){
		Class<? extends EntityLiving> c = ent.getClass();
		for(Class<? extends EntityLiving> b : values.keySet()){
			if(b.isAssignableFrom(c) || b.isInstance(ent)){
				return values.get(b);
			}
		}
		return 1;
	}

	public static int getGem(EntityLiving ent) {
		return Math.max(1, getValue(ent)/2);
	}
}
