package com.rk_exxec.getrotateditem.client;

import fuzs.fastitemframes.world.level.block.entity.ItemFrameBlockEntity;

import com.rk_exxec.getrotateditem.client.provider.FastItemFrameRotationProvider;

import fuzs.fastitemframes.world.level.block.ItemFrameBlock;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

@WailaPlugin
public class JadePlugin implements IWailaPlugin {
    
    @Override
    public void registerClient(IWailaClientRegistration r) {
        r.registerBlockComponent(FastItemFrameRotationProvider.INSTANCE,
                ItemFrameBlock.class);
    }

    // @Override
    // public void register(IWailaCommonRegistration r) {
    //     r.registerBlockDataProvider(FastItemFrameRotationProvider.INSTANCE,
    //             ItemFrameBlockEntity.class);
    // }
} 
