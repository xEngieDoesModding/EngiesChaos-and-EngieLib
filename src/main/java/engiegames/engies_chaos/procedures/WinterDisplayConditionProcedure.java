package engiegames.engies_chaos.procedures;

import net.minecraft.world.level.LevelAccessor;

import engiegames.engies_chaos.network.EngiesChaosModVariables;

public class WinterDisplayConditionProcedure {
	public static boolean execute(LevelAccessor world) {
		if (EngiesChaosModVariables.MapVariables.get(world).seasonwinter == true) {
			return true;
		} else if (EngiesChaosModVariables.MapVariables.get(world).seasonwinter == false) {
			return false;
		}
		return false;
	}
}