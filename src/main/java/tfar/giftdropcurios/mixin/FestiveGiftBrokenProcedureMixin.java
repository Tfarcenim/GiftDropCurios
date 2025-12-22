package tfar.giftdropcurios.mixin;

import net.mcreator.giftdrop.network.GiftDropModVariables;
import net.mcreator.giftdrop.procedures.FestiveGiftBrokenProcedure;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.registries.ForgeRegistries;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

import java.util.Iterator;

@Mixin(FestiveGiftBrokenProcedure.class)
//@Debug(export = true)
public class FestiveGiftBrokenProcedureMixin {

    /*@Inject(method = "execute",at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Mth;nextInt(Lnet/minecraft/util/RandomSource;II)I",
            ordinal = 1)
            , cancellable = true)
    private static void never(LevelAccessor world, double x, double y, double z, Entity entity, CallbackInfo ci) {
        ci.cancel();
    }*/

    private static boolean hasRecipe(ServerPlayer _ent, ResourceLocation recipe) {
        return _ent.getRecipeBook().contains(recipe);
    }

    /**
     * @author
     * @reason
     */
    @Overwrite(remap = false)
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        Level level = (Level) world;
        if (entity != null) {
            if (entity instanceof ServerPlayer _serverPlayer) {
                if (hasRecipe(_serverPlayer, new ResourceLocation("gift_drop:green_gift_recipe"))) {
                    _serverPlayer.awardRecipesByKey(new ResourceLocation[]{new ResourceLocation("gift_drop:green_gift_recipe")});
                    _serverPlayer.awardRecipesByKey(new ResourceLocation[]{new ResourceLocation("gift_drop:orange_gift_recipe")});
                    _serverPlayer.awardRecipesByKey(new ResourceLocation[]{new ResourceLocation("gift_drop:brown_gift_recipe")});
                    _serverPlayer.awardRecipesByKey(new ResourceLocation[]{new ResourceLocation("gift_drop:cyan_gift_recipe")});
                    _serverPlayer.awardRecipesByKey(new ResourceLocation[]{new ResourceLocation("gift_drop:white_gift_recipe")});
                    _serverPlayer.awardRecipesByKey(new ResourceLocation[]{new ResourceLocation("gift_drop:red_gift_recipe")});
                }

                if (entity.getCapability(GiftDropModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new GiftDropModVariables.PlayerVariables()).WasNaughty) {
                    if (entity.getCapability(GiftDropModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse(new GiftDropModVariables.PlayerVariables()).TimesNaughty > 2.0) {
                        label430:
                        {
                            if (_serverPlayer.level() instanceof ServerLevel && _serverPlayer.getAdvancements().getOrStartProgress(_serverPlayer.server.getAdvancements().getAdvancement(new ResourceLocation("gift_drop:certified_coal_collector"))).isDone()) {
                                break label430;
                            }

                            if (entity instanceof ServerPlayer _player) {
                                Advancement _adv = _player.server.getAdvancements().getAdvancement(new ResourceLocation("gift_drop:certified_coal_collector"));
                                AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
                                if (!_ap.isDone()) {
                                    for (String criteria : _ap.getRemainingCriteria()) {
                                        _player.getAdvancements().award(_adv, criteria);
                                    }
                                }
                            }
                        }
                    }

                    boolean _setval = false;
                    entity.getCapability(GiftDropModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent((capability) -> {
                        capability.WasNaughty = _setval;
                        capability.syncPlayerVariables(entity);
                    });
                    if (!level.isClientSide()) {
                        level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("gift_drop:naughty_player_open_gift")), SoundSource.NEUTRAL, 1.0F, (float) Mth.nextDouble(RandomSource.create(), 0.5, 1.5));
                    } else {
                        level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("gift_drop:naughty_player_open_gift")), SoundSource.NEUTRAL, 1.0F, (float) Mth.nextDouble(RandomSource.create(), 0.5, 1.5), false);
                    }

                    if (world instanceof ServerLevel serverLevel) {
                        serverLevel.sendParticles(ParticleTypes.ANGRY_VILLAGER, x + 0.5, y, z + 0.5, 10, 0.3, 0.3, 0.3, 0.3);
                    }

                    /*for (index17 = 0; index17 < Mth.nextInt(RandomSource.create(), 4, 6); ++index17) {
                        if (world instanceof ServerLevel) {
                            entityToSpawn = new ItemEntity(level, x + 0.5, y, z + 0.5, new ItemStack(Items.COAL));
                            entityToSpawn.setPickUpDelay(0);
                            level.addFreshEntity(entityToSpawn);
                        }
                    }*/
                } else {
                    if (!level.isClientSide()) {
                        level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("gift_drop:party_sounds")), SoundSource.NEUTRAL, 1.0F, (float) Mth.nextDouble(RandomSource.create(), 0.5, 1.5));
                    } else {
                        level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("gift_drop:party_sounds")), SoundSource.NEUTRAL, 1.0F, (float) Mth.nextDouble(RandomSource.create(), 0.5, 1.5), false);
                    }

                    if (world instanceof ServerLevel serverLevel) {
                        serverLevel.sendParticles(ParticleTypes.POOF, x + 0.5, y + 0.2, z + 0.5, 10, 0.0, 0.0, 0.0, 0.1);
                    }

                }
            }
        }
    }
}
