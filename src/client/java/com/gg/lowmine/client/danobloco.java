package com.gg.lowmine.client;

import com.ibm.icu.text.RelativeDateTimeFormatter.Direction;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.AttackBlockCallback;

import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.world.World;
import net.minecraft.advancement.criterion.PlayerHurtEntityCriterion;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.server.world.ServerWorld;
import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.fabricmc.api.ModInitializer;
import com.ibm.icu.text.RelativeDateTimeFormatter.Direction;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.entity.Entity;

    public class danobloco implements ModInitializer {

   
        @Override
        public void onInitialize() {
                System.out.println("DANOBLOCO INICIADO!");
            AttackBlockCallback.EVENT.register((player, world, hand, pos, Direction) -> {
        System.out.println("DANOBLOCO INICIADO!");
                BlockState state = world.getBlockState(pos);

                    if (!player.isSpectator()
                    && player.getMainHandStack().isEmpty()
                    //&& state.isToolRequired()
                    && world instanceof ServerWorld serverWorld) {
                        System.out.println(world.isClient());

                        
                           
                           player.damage(
                            serverWorld,
                            world.getDamageSources().generic(),
                            1.0F
                        
                           );
                            

                    }
                    return ActionResult.PASS;
            });

        }
}
        

