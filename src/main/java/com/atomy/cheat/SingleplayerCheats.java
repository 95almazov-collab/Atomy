package com.atomy.cheat;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.client.Minecraft;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class SingleplayerCheats {
    public enum Mode {
        FLIGHT, GODMODE, SPEED, HIGH_JUMP, NIGHT_VISION, WATER_BREATHING,
        FIRE_RESISTANCE, NO_FALL, NO_CLIP, MOB_ESP, AUTO_HEAL, HASTE, STRENGTH
    }

    public enum Action {
        HEAL, CREATIVE, SURVIVAL, KILL_MOBS, DAY, CLEAR_WEATHER, GIVE_KIT, TELEPORT_UP
    }

    private static final Set<Mode> ACTIVE = ConcurrentHashMap.newKeySet();
    private static final UUID SPEED_MODIFIER_ID = UUID.fromString("6b38aab7-ea74-4db4-bfa3-1d44c38c17d1");
    private static int tickCounter;

    private SingleplayerCheats() {}

    public static boolean isEnabled(Mode mode) {
        return ACTIVE.contains(mode);
    }

    public static boolean toggle(Mode mode) {
        boolean enabled;
        if (ACTIVE.remove(mode)) {
            enabled = false;
        } else {
            ACTIVE.add(mode);
            enabled = true;
        }
        final boolean state = enabled;
        runOnServer(player -> applyMode(player, mode, state));
        return enabled;
    }

    public static void resetLocalState() {
        ACTIVE.clear();
        tickCounter = 0;
    }

    public static void tickSingleplayer() {
        Minecraft minecraft = Minecraft.getInstance();
        MinecraftServer server = minecraft.getSingleplayerServer();
        if (server == null || minecraft.player == null) return;

        if (!(isEnabled(Mode.NO_FALL) || isEnabled(Mode.NO_CLIP)
                || isEnabled(Mode.AUTO_HEAL) || isEnabled(Mode.MOB_ESP))) return;

        UUID playerId = minecraft.player.getUUID();
        int tick = ++tickCounter;
        boolean noFall = isEnabled(Mode.NO_FALL);
        boolean noClip = isEnabled(Mode.NO_CLIP);
        boolean autoHeal = isEnabled(Mode.AUTO_HEAL);
        boolean mobEsp = isEnabled(Mode.MOB_ESP);

        server.execute(() -> {
            ServerPlayer player = server.getPlayerList().getPlayer(playerId);
            if (player == null) return;

            if (noFall) player.fallDistance = 0.0F;
            player.noPhysics = noClip;

            if (autoHeal && tick % 10 == 0) {
                player.setHealth(player.getMaxHealth());
                player.getFoodData().setFoodLevel(20);
                player.getFoodData().setSaturation(20.0F);
            }

            if (mobEsp && tick % 20 == 0 && player.level() instanceof ServerLevel level) {
                for (Mob mob : level.getEntitiesOfClass(Mob.class,
                        player.getBoundingBox().inflate(64.0D), Mob::isAlive)) {
                    mob.addEffect(new MobEffectInstance(MobEffects.GLOWING, 40, 0, true, false));
                }
            }
        });
    }

    public static void runAction(Action action) {
        runOnServer(player -> {
            ServerLevel level = (ServerLevel) player.level();
            switch (action) {
                case HEAL -> {
                    player.setHealth(player.getMaxHealth());
                    player.getFoodData().setFoodLevel(20);
                    player.getFoodData().setSaturation(20.0F);
                    player.removeAllEffects();
                }
                case CREATIVE -> player.setGameMode(GameType.CREATIVE);
                case SURVIVAL -> player.setGameMode(GameType.SURVIVAL);
                case KILL_MOBS -> {
                    for (Mob mob : level.getEntitiesOfClass(Mob.class,
                            player.getBoundingBox().inflate(48.0D), Mob::isAlive)) {
                        mob.discard();
                    }
                }
                case DAY -> level.setDayTime(1000L);
                case CLEAR_WEATHER -> level.setWeatherParameters(12000, 0, false, false);
                case GIVE_KIT -> giveKit(player);
                case TELEPORT_UP -> player.teleportTo(player.getX(),
                        Math.min(level.getMaxBuildHeight() - 3.0D, player.getY() + 32.0D),
                        player.getZ());
            }
        });
    }

    private static void giveKit(ServerPlayer player) {
        ItemStack[] kit = {
                new ItemStack(Items.NETHERITE_SWORD),
                new ItemStack(Items.NETHERITE_PICKAXE),
                new ItemStack(Items.NETHERITE_AXE),
                new ItemStack(Items.NETHERITE_HELMET),
                new ItemStack(Items.NETHERITE_CHESTPLATE),
                new ItemStack(Items.NETHERITE_LEGGINGS),
                new ItemStack(Items.NETHERITE_BOOTS),
                new ItemStack(Items.ELYTRA),
                new ItemStack(Items.TOTEM_OF_UNDYING, 3),
                new ItemStack(Items.ENCHANTED_GOLDEN_APPLE, 16),
                new ItemStack(Items.FIREWORK_ROCKET, 64)
        };
        for (ItemStack stack : kit) {
            if (!player.getInventory().add(stack)) player.drop(stack, false);
        }
    }

    private static void applyMode(ServerPlayer player, Mode mode, boolean enabled) {
        switch (mode) {
            case FLIGHT -> {
                player.getAbilities().mayfly = enabled || player.isCreative() || player.isSpectator();
                if (enabled) player.getAbilities().flying = true;
                else if (!player.isCreative() && !player.isSpectator()) player.getAbilities().flying = false;
                player.onUpdateAbilities();
            }
            case GODMODE -> player.setInvulnerable(enabled);
            case SPEED -> {
                AttributeInstance attribute = player.getAttribute(Attributes.MOVEMENT_SPEED);
                if (attribute != null) {
                    attribute.removeModifier(SPEED_MODIFIER_ID);
                    if (enabled) {
                        attribute.addTransientModifier(new AttributeModifier(
                                SPEED_MODIFIER_ID, "ATOMY singleplayer speed", 2.0D,
                                AttributeModifier.Operation.MULTIPLY_TOTAL));
                    }
                }
            }
            case HIGH_JUMP -> setEffect(player, MobEffects.JUMP, enabled, 3);
            case NIGHT_VISION -> setEffect(player, MobEffects.NIGHT_VISION, enabled, 0);
            case WATER_BREATHING -> setEffect(player, MobEffects.WATER_BREATHING, enabled, 0);
            case FIRE_RESISTANCE -> setEffect(player, MobEffects.FIRE_RESISTANCE, enabled, 0);
            case NO_FALL -> {
                if (enabled) player.fallDistance = 0.0F;
            }
            case NO_CLIP -> player.noPhysics = enabled;
            case MOB_ESP, AUTO_HEAL -> { }
            case HASTE -> setEffect(player, MobEffects.DIG_SPEED, enabled, 5);
            case STRENGTH -> setEffect(player, MobEffects.DAMAGE_BOOST, enabled, 4);
        }
    }

    private static void setEffect(ServerPlayer player, MobEffect effect, boolean enabled, int amplifier) {
        player.removeEffect(effect);
        if (enabled) {
            player.addEffect(new MobEffectInstance(effect, 1_000_000, amplifier, false, false));
        }
    }

    private static void runOnServer(java.util.function.Consumer<ServerPlayer> operation) {
        Minecraft minecraft = Minecraft.getInstance();
        MinecraftServer server = minecraft.getSingleplayerServer();
        if (server == null || minecraft.player == null) return;

        UUID playerId = minecraft.player.getUUID();
        server.execute(() -> {
            ServerPlayer player = server.getPlayerList().getPlayer(playerId);
            if (player != null) operation.accept(player);
        });
    }
}
