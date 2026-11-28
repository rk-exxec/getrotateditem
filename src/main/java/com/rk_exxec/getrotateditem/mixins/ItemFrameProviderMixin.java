package com.rk_exxec.getrotateditem.mixins;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;

import net.minecraft.network.chat.Component;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraftforge.registries.ForgeRegistries;
import snownee.jade.addon.vanilla.ItemFrameProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.ui.IElementHelper;

@Mixin(ItemFrameProvider.class)
public class ItemFrameProviderMixin {

    @WrapOperation(
        method = "appendTooltip",
        at = @At(
            value = "INVOKE",
            target = "Lsnownee/jade/api/ITooltip;add(Lnet/minecraft/network/chat/Component;)V"
        ),
        remap = false
    )
    private void wrapTooltipAdd(ITooltip tooltip, Component component, Operation<Void> original, @Local ItemFrame itemFrame) {
        original.call(tooltip, component);
        var attachedState = itemFrame.level().getBlockState(itemFrame.getPos());
        var attachedBlock = attachedState.getBlock();
        int rot = itemFrame.getRotation();
        String text = "🗘×" + rot;
        if(ForgeRegistries.BLOCKS.getKey(attachedBlock).equals(ResourceLocation.fromNamespaceAndPath("botania", "corporea_funnel")))
            text += " = " + (1 << rot);
        tooltip.add(IElementHelper.get()
                .text(Component.literal(text)));
    }
}
