package io.github.createtechified.evolutioncore;

import com.gregtechceu.gtceu.api.data.chemical.material.event.PostMaterialEvent;
import com.gregtechceu.gtceu.common.data.GTItems;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.createtechified.evolutioncore.common.overhaul.RemoveAllOresBiomeModifier;
import io.github.createtechified.evolutioncore.common.registry.EvoBlocks;
import io.github.createtechified.evolutioncore.common.registry.EvoElements;
import io.github.createtechified.evolutioncore.common.registry.EvoItems;
import io.github.createtechified.evolutioncore.common.registry.EvoMaterials;
import io.github.createtechified.evolutioncore.common.registry.EvoModifications;
import io.github.createtechified.evolutioncore.common.registry.EvoTabs;
import io.github.createtechified.evolutioncore.common.registry.machines.EvoMachineLoader;
import io.github.createtechified.evolutioncore.common.registry.recipes.EvoRecipeInitializer;
import io.github.createtechified.evolutioncore.common.registry.recipes.EvoRecipeRemovals;
import io.github.createtechified.evolutioncore.common.registry.recipes.EvoRecipeTypes;
import io.github.createtechified.evolutioncore.datagen.EvoDatagen;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.biome.Biome;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.RegisterEvent;

import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;

@Mod(Reference.MODID)
public class EvolutionCoreMod {
    private static boolean didRunRegistration = false;
    public static final DeferredRegister<MapCodec<? extends BiomeModifier>> BIOME_MODIFIER_SERIALIZERS =
            DeferredRegister.create(NeoForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, Reference.MODID);

    public static final DeferredHolder<MapCodec<? extends BiomeModifier>, MapCodec<RemoveAllOresBiomeModifier>> REMOVE_ALL_ORES =
            BIOME_MODIFIER_SERIALIZERS.register("remove_all_ores",
                    () -> RecordCodecBuilder.mapCodec(instance ->
                            instance.group(
                                    Biome.LIST_CODEC.fieldOf("biomes").forGetter(RemoveAllOresBiomeModifier::biomes)
                            ).apply(instance, RemoveAllOresBiomeModifier::new)
                    )
            );

    public static final ResourceKey<DamageType> GREW_TOO_MUCH =
            ResourceKey.create(Registries.DAMAGE_TYPE, id("grew_too_much"));

    private static final ResourceLocation GROWTH_MEDIUM_BUCKET_ID =
            ResourceLocation.fromNamespaceAndPath("gtceu", "sterilized_growth_medium_bucket");

    // item tooltips, i didn't know where to put it so uhh
    private static final Map<ResourceLocation, String> ITEM_TOOLTIPS = Map.of(
            id("quantum_infused_stem_cells"), "evolutioncore.tooltip.quantum_infused_stem_cells",
            id("neuralium_boule"), "evolutioncore.tooltip.raw_circuit",
            id("neuralium_wafer"), "evolutioncore.tooltip.raw_circuit",
            id("quantum_infused_neuralium_boule"), "evolutioncore.tooltip.raw_circuit",
            id("quantum_infused_neuralium_wafer"), "evolutioncore.tooltip.raw_circuit",
            id("gps_device"), "evolutioncore.tooltip.gps_device"
    );

    public EvolutionCoreMod(IEventBus bus, ModContainer container) {
        bus.register(this);
        BIOME_MODIFIER_SERIALIZERS.register(bus);
        Reference.REGISTRATE.registerEventListeners(bus);

        Reference.REGISTRATE.addRawLang("death.attack.grew_too_much", "%1$s grew too much");

        // probably a better way to do it ngl
        NeoForge.EVENT_BUS.addListener((ItemTooltipEvent event) ->
                Optional.ofNullable(ITEM_TOOLTIPS.get(BuiltInRegistries.ITEM.getKey(event.getItemStack().getItem())))
                        .ifPresent(key -> event.getToolTip().add(1, Component.translatable(key).withStyle(ChatFormatting.GRAY))));

        // edible stem cells.. yum
        bus.addListener((ModifyDefaultComponentsEvent event) -> {
            event.modify(GTItems.STEM_CELLS.get(), builder -> builder.set(DataComponents.FOOD,
                    new FoodProperties.Builder()
                            .nutrition(2)
                            .saturationModifier(0.1f)
                            .alwaysEdible()
                            .build()));

            // edible quantum infused stem cells :catyes:
            event.modify(EvoItems.STEM_CELL_INFUSED.get(), builder -> builder.set(DataComponents.FOOD,
                    new FoodProperties.Builder()
                            .nutrition(2)
                            .saturationModifier(0.1f)
                            .alwaysEdible()
                            .build()));

            // drinkable sterile growth medium bucket
            BuiltInRegistries.ITEM.getOptional(GROWTH_MEDIUM_BUCKET_ID).ifPresentOrElse(
                    bucket -> event.modify(bucket, builder -> builder.set(DataComponents.FOOD,
                            new FoodProperties.Builder()
                                    .nutrition(0)
                                    .saturationModifier(0f)
                                    .alwaysEdible()
                                    .build())),
                    () -> Reference.LOGGER.warn("Could not find {}. growth medium bucket will not be drinkable",
                            GROWTH_MEDIUM_BUCKET_ID));
        });

        NeoForge.EVENT_BUS.addListener((PlayerInteractEvent.RightClickItem event) -> {
            if (BuiltInRegistries.ITEM.getKey(event.getItemStack().getItem()).equals(GROWTH_MEDIUM_BUCKET_ID)
                    && event.getEntity().isShiftKeyDown()) {
                event.getEntity().startUsingItem(event.getHand());
                event.setCancellationResult(InteractionResult.CONSUME);
                event.setCanceled(true);
            }
        });
        NeoForge.EVENT_BUS.addListener((PlayerInteractEvent.RightClickBlock event) -> {
            if (BuiltInRegistries.ITEM.getKey(event.getItemStack().getItem()).equals(GROWTH_MEDIUM_BUCKET_ID)
                    && event.getEntity().isShiftKeyDown()) {
                event.getEntity().startUsingItem(event.getHand());
                event.setCancellationResult(InteractionResult.CONSUME);
                event.setCanceled(true);
            }
        });

        NeoForge.EVENT_BUS.addListener((LivingEntityUseItemEvent.Finish event) -> {
            if (!(event.getEntity() instanceof ServerPlayer player)) return;
            ItemStack stack = event.getItem();

            boolean quantum = stack.is(EvoItems.STEM_CELL_INFUSED.get());
            if (stack.is(GTItems.STEM_CELLS.get()) || quantum) {
                player.server.getPlayerList().broadcastSystemMessage(
                        Component.empty().append(player.getDisplayName()).append(": Yum!"), false);

                if (quantum) {
                    Holder<MobEffect> effect = BuiltInRegistries.MOB_EFFECT.getRandom(player.getRandom()).orElseThrow();
                    if (effect.value().isInstantenous()) {
                        effect.value().applyInstantenousEffect(player, null, player, 2, 1.0);
                    } else {
                        player.addEffect(new MobEffectInstance(effect, 200, 2));
                    }
                } else {
                    player.addEffect(new MobEffectInstance(
                            player.getRandom().nextFloat() < 0.75f ? MobEffects.REGENERATION : MobEffects.WITHER,
                            200, 2));
                }
            } else if (BuiltInRegistries.ITEM.getKey(stack.getItem()).equals(GROWTH_MEDIUM_BUCKET_ID)) {
                event.setResultStack(new ItemStack(Items.BUCKET));
                Holder<DamageType> type = player.level().registryAccess()
                        .registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(GREW_TOO_MUCH);
                player.hurt(new DamageSource(type), Float.MAX_VALUE);
            }
        });
    }

    @SubscribeEvent
    private void onRegister(RegisterEvent event) {
        if (didRunRegistration) return;
        didRunRegistration = true;

        EvoTabs.init();
        Reference.REGISTRATE.defaultCreativeTab(EvoTabs.EVOLUTIONCORE_MAIN.getKey()); // TODO: actually fix this
        EvoItems.init();
        EvoBlocks.init();
        EvoRecipeTypes.init();
        EvoMachineLoader.init();
        EvoElements.init();
        EvoMaterials.init();

        EvoDatagen.registrateDatagen();
    }

    @SubscribeEvent
    private void modifyMaterials(PostMaterialEvent event) {
        EvoModifications.materials();
    }

    public static void addRecipes(RecipeOutput provider) {
        EvoRecipeInitializer.init(provider);
    }

    public static void removeRecipes(Consumer<ResourceLocation> provider) {
        EvoRecipeRemovals.init(provider);
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(Reference.MODID, path);
    }
}