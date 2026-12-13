package io.github.ericbrannigan.battle_of_lilith.game;

public class PotionItem extends ConsumableItem {
    private PotionEffect effect;

    public void setEffect(PotionEffect effect) { this.effect = effect; }
    public PotionEffect getEffect() { return effect; }
}