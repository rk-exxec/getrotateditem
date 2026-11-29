package com.rk_exxec.getrotateditem.client.provider;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.decoration.ItemFrame;
import snownee.jade.api.config.IPluginConfig;
import snownee.jade.api.ui.IElement;
import snownee.jade.api.ui.IElementHelper;

public class CommonItemFrameFormatter {
    private static final int[] rotationAmountMap = {1, 2, 4, 8, 16, 32, 48, 64};
    public static IElement getRotationString(ItemFrame itemFrame, IPluginConfig config) {
        var attachedPos = itemFrame.getPos().relative(itemFrame.getDirection().getOpposite());
        var attachedBlock = itemFrame.level().getBlockState(attachedPos).getBlock();
        
        int rot = itemFrame.getRotation();
        String text = "🗘 " + rot;
        if (AdditionalFormattingConfig.shouldApply(attachedBlock, config))
            text += " = " + resolveRotationAmount(rot) + " items";
        return IElementHelper.get().text(Component.literal(text));
    }

    static int resolveRotationAmount(int rot){
        return rotationAmountMap[rot];
    }
}
