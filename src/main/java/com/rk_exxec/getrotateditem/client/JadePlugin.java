package com.rk_exxec.getrotateditem.client;

import net.minecraft.world.entity.decoration.ItemFrame;

import com.rk_exxec.getrotateditem.client.provider.AdditionalFormattingConfig;
import com.rk_exxec.getrotateditem.client.provider.FastItemFrameRotationProvider;
import com.rk_exxec.getrotateditem.client.provider.ItemFrameProvider;

import fuzs.fastitemframes.world.level.block.ItemFrameBlock;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

@WailaPlugin
public class JadePlugin implements IWailaPlugin {
    
    @Override
    public void registerClient(IWailaClientRegistration r) {
        AdditionalFormattingConfig.register(r);
        r.registerBlockComponent(FastItemFrameRotationProvider.INSTANCE, ItemFrameBlock.class);
        r.registerEntityComponent(ItemFrameProvider.INSTANCE, ItemFrame.class);
    }



    // @Override
    // public void register(IWailaCommonRegistration r) {
    //     r.registerBlockDataProvider(FastItemFrameRotationProvider.INSTANCE,
    //             ItemFrameBlockEntity.class);
    // }
} 
