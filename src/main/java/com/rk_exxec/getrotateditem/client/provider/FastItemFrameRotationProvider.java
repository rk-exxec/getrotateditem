package com.rk_exxec.getrotateditem.client.provider;
import com.rk_exxec.getrotateditem.Main;

import fuzs.fastitemframes.world.level.block.entity.ItemFrameBlockEntity;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraftforge.registries.ForgeRegistries;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;
import snownee.jade.api.ui.IElementHelper;



@SuppressWarnings("null")
public enum FastItemFrameRotationProvider implements IBlockComponentProvider{
    INSTANCE;
    final String ROT_KEY = Main.MODID+":rot";

    @Override
    public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
        ItemFrame itemFrame = ((ItemFrameBlockEntity) accessor.getBlockEntity()).getEntityRepresentation();
        if(itemFrame.getItem().isEmpty()) return ;
        var attachedBlock = itemFrame.level().getBlockState(itemFrame.getPos()).getBlock();
        
        int rot = itemFrame.getRotation();
        String text = "🗘×" + rot;
        if(ForgeRegistries.BLOCKS.getKey(attachedBlock).equals(ResourceLocation.fromNamespaceAndPath("botania", "corporea_funnel")))
            text += " = " + (1 << rot);
        tooltip.add(IElementHelper.get()
                .text(Component.literal(text)));
    }

    @Override
    public ResourceLocation getUid() {
        return ResourceLocation.fromNamespaceAndPath(Main.MODID, "rot");
    }
   
}
