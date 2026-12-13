package io.github.ericbrannigan.battle_of_lilith.game;

public class DotItem extends ConsumableItem {
    private DotEffect effect;

    public void setEffect(DotEffect effect) { this.effect = effect; }
    public DotEffect getEffect() { return effect; }
}