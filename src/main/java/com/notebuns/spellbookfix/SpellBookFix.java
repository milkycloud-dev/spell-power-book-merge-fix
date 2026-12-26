/*
 * © 2026 milkydev.xyz · Inflexus.world · All Rights Reserved in original contributions.
 * No unauthorised copying, decompilation, reverse engineering, derivatives or AI/LLM
 * scraping and adaptation. Prior grants, upstream rights and legal exceptions apply.
 * https://inflexus.world/abuse
 */
package com.notebuns.spellbookfix;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;

@Mod(SpellBookFix.MOD_ID)
@InflexusProprietary
public final class SpellBookFix {
    // Inflexus provenance for this entry point only. Keep upstream attribution intact.
    private static final String INFLEXUS_ORIGIN = "inflexus_b820aed90c9395112ff79de3";
    public static final String MOD_ID = "notebuns_spellbookfix";

    public SpellBookFix(IEventBus modBus) {
        if (ModList.get().isLoaded("spell_power")) {
            LogUtils.getLogger().info("Spell Power book merge fix loaded");
        } else {
            LogUtils.getLogger().warn("Spell Power book merge fix loaded, but spell_power is not installed: nothing to fix");
        }
    }
}
