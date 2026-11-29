package com.rk_exxec.getrotateditem.client.provider;

import com.rk_exxec.getrotateditem.Main;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.ForgeRegistries;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.config.IPluginConfig;

import java.util.HashSet;
import java.util.Set;

public final class AdditionalFormattingConfig {
    private record ParsedWhitelist(Set<ResourceLocation> blockIds, boolean valid) {
    }

    private static final String DEFAULT_WHITELIST = "botania:corporea_funnel";
    private static final ResourceLocation WHITELIST =
            ResourceLocation.fromNamespaceAndPath(Main.MODID, "additional_formatting.whitelist");
    private static final ResourceLocation ADDITIONAL_FORMATTING =
            ResourceLocation.fromNamespaceAndPath(Main.MODID, "additional_formatting");
    private static volatile ParsedWhitelist cachedWhitelist;

    private AdditionalFormattingConfig() {
    }

    public static void register(IWailaClientRegistration registration) {
        registration.addConfig(ADDITIONAL_FORMATTING, true);
        registration.addConfig(WHITELIST, DEFAULT_WHITELIST, AdditionalFormattingConfig::isValidBlockList);
        invalidateWhitelist();
        registration.addConfigListener(WHITELIST, key -> invalidateWhitelist());
    }

    public static boolean shouldApply(Block block, IPluginConfig config) {
        if (!config.get(ADDITIONAL_FORMATTING)) {
            return false;
        }

        ResourceLocation blockId = ForgeRegistries.BLOCKS.getKey(block);
        if (blockId == null) {
            return false;
        }

        ParsedWhitelist whitelist = getWhitelist(config);
        return whitelist.valid() && (whitelist.blockIds().isEmpty() || whitelist.blockIds().contains(blockId));
    }

    private static ParsedWhitelist getWhitelist(IPluginConfig config) {
        ParsedWhitelist whitelist = cachedWhitelist;
        if (whitelist == null) {
            synchronized (AdditionalFormattingConfig.class) {
                whitelist = cachedWhitelist;
                if (whitelist == null) {
                    whitelist = parseBlockList(config.getString(WHITELIST));
                    cachedWhitelist = whitelist;
                }
            }
        }
        return whitelist;
    }

    private static void invalidateWhitelist() {
        synchronized (AdditionalFormattingConfig.class) {
            cachedWhitelist = null;
        }
    }

    private static ParsedWhitelist parseBlockList(String value) {
        Set<ResourceLocation> blockIds = new HashSet<>();
        boolean valid = true;
        for (String entry : value.split("[,\\s]+")) {
            if (entry.isEmpty()) {
                continue;
            }

            ResourceLocation blockId = ResourceLocation.tryParse(entry);
            if (blockId == null) {
                valid = false;
            } else {
                blockIds.add(blockId);
            }
        }
        return new ParsedWhitelist(Set.copyOf(blockIds), valid);
    }

    private static boolean isValidBlockList(String value) {
        return parseBlockList(value).valid();
    }
}
