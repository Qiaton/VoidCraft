package com.example.voidcraft.Item.custom.ModuleItem.ModuleType;

import com.example.voidcraft.Effect.VoidBlackHoleInstance;
import com.example.voidcraft.Effect.VoidRingInstance;
import com.example.voidcraft.ModDataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

import java.util.function.Consumer;

public class TearBlackHoleModule extends BlackHoleModule {
    protected static final int TEAR_FORM = 0;
    protected static final int ANNIHILATION_FORM = 1;
    private static final int TEAR_CORE_COLOR = 0x030411;
    private static final int TEAR_COLOR = 0x4854D2;
    private static final int ANNIHILATION_CORE_COLOR = 0x010006;
    private static final int ANNIHILATION_COLOR = 0x38105B;
    private static final VoidRingInstance.Preset TEAR_ARRIVAL_LIGHT = makeArrivalLight(TEAR_CORE_COLOR);
    private static final VoidRingInstance.Preset ANNIHILATION_ARRIVAL_LIGHT = makeArrivalLight(ANNIHILATION_CORE_COLOR);
    private static final VoidBlackHoleInstance.Config TEAR_PREVIEW_BLACK_HOLE = makePreviewBlackHole(TEAR_CORE_COLOR, TEAR_COLOR);
    private static final VoidBlackHoleInstance.Config ANNIHILATION_PREVIEW_BLACK_HOLE = makePreviewBlackHole(ANNIHILATION_CORE_COLOR, ANNIHILATION_COLOR);

    public TearBlackHoleModule(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(
            ItemStack stack,
            TooltipContext context,
            TooltipDisplay tooltipDisplay,
            Consumer<Component> tooltipAdder,
            TooltipFlag flag
    ) {
        super.appendHoverText(stack, context, tooltipDisplay, tooltipAdder, flag);
        tooltipAdder.accept(Component.translatable(
                "tooltip.void_craft.black_hole.form",
                getFormName(stack)
        ));
        tooltipAdder.accept(Component.translatable(
                "tooltip.void_craft.black_hole.switch_form",
                Component.keybind("key.voidcraft.switch_module_form")
        ));
    }

    @Override
    protected boolean canTurnForm() {
        return true;
    }

    @Override
    protected void doTurnForm(ItemStack stack) {
        stack.set(
                ModDataComponents.BLACK_HOLE_FORM.value(),
                isAnnihilationForm(stack) ? TEAR_FORM : ANNIHILATION_FORM
        );
    }

    @Override
    public VoidBlackHoleInstance.Config getPreviewBlackHole(ItemStack moduleStack) {
        return isAnnihilationForm(moduleStack) ? ANNIHILATION_PREVIEW_BLACK_HOLE : TEAR_PREVIEW_BLACK_HOLE;
    }

    @Override
    public VoidBlackHoleInstance.Config getPreviewBlackHole() {
        return TEAR_PREVIEW_BLACK_HOLE;
    }

    @Override
    protected VoidRingInstance.Preset getArrivalLight(ItemStack moduleStack) {
        return isAnnihilationForm(moduleStack) ? ANNIHILATION_ARRIVAL_LIGHT : TEAR_ARRIVAL_LIGHT;
    }

    @Override
    protected VoidRingInstance.Preset getArrivalLight() {
        return TEAR_ARRIVAL_LIGHT;
    }

    @Override
    protected int getCoreColor(ItemStack moduleStack) {
        return isAnnihilationForm(moduleStack) ? ANNIHILATION_CORE_COLOR : TEAR_CORE_COLOR;
    }

    @Override
    protected int getCoreColor() {
        return TEAR_CORE_COLOR;
    }

    @Override
    protected int getColor(ItemStack moduleStack) {
        return isAnnihilationForm(moduleStack) ? ANNIHILATION_COLOR : TEAR_COLOR;
    }

    @Override
    protected int getColor() {
        return TEAR_COLOR;
    }

    @Override
    protected float getCoreDamage(Stats stats) {
        return 1.0F + stats.level() * 0.6F;
    }

    @Override
    protected boolean canHurtPlayers(ItemStack moduleStack) {
        return isAnnihilationForm(moduleStack);
    }

    @Override
    protected boolean canPullPlayers(ItemStack moduleStack) {
        return isAnnihilationForm(moduleStack);
    }

    protected int getDefaultForm() {
        return TEAR_FORM;
    }

    protected boolean isAnnihilationForm(ItemStack stack) {
        return stack.getOrDefault(ModDataComponents.BLACK_HOLE_FORM.get(), getDefaultForm()) == ANNIHILATION_FORM;
    }

    private Component getFormName(ItemStack stack) {
        String id = isAnnihilationForm(stack) ? "all" : "no_players";
        return Component.translatable("black_hole_form.void_craft." + id);
    }
}
