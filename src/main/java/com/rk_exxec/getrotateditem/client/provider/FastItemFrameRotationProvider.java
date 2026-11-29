package com.rk_exxec.getrotateditem.client.provider;
import com.rk_exxec.getrotateditem.Main;

import fuzs.fastitemframes.world.level.block.entity.ItemFrameBlockEntity;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.decoration.ItemFrame;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;



@SuppressWarnings("null")
public enum FastItemFrameRotationProvider implements IBlockComponentProvider{
    INSTANCE;
    final String ROT_KEY = Main.MODID+":rot";

    @Override
    public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
        ItemFrame itemFrame = ((ItemFrameBlockEntity) accessor.getBlockEntity()).getEntityRepresentation();
        if(itemFrame.getItem().isEmpty()) return ;

        tooltip.add(CommonItemFrameFormatter.getRotationString(itemFrame, config));
    }

    @Override
    public ResourceLocation getUid() {
        return ResourceLocation.fromNamespaceAndPath(Main.MODID, "rot");
    }
   
}
