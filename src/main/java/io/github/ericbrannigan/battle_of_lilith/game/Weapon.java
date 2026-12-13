package io.github.ericbrannigan.battle_of_lilith.game;


import io.github.ericbrannigan.battle_of_lilith.game.Enums.WeaponType;

public class Weapon implements Item {
    private  String id;
    private  String name;
    private WeaponType weaponType;
    private float damage;
    private int delay;
    //need to fix implementation of statBonuses


    public Weapon(){};

    public void setId(String id){ this.id = id; }
    public String getId(){ return this.id; }

    public void setName(String name){ this.name = name; }
    public String getName(){ return this.name; }

    @Override
    public void setDescription(String description) {

    }

    @Override
    public String getDescription() {
        return "";
    }

    @Override
    public String getType() {
        return "";
    }

    @Override
    public void setType(String type) {

    }

    public void setDamage(float damage){ this.damage = damage; }
    public float getDamage(){ return this.damage; }

    public void setType(WeaponType weaponType){ this.weaponType = weaponType;}
    public WeaponType getWeaponType(){ return this.weaponType; }

    public void setDelay(int delay){ this.delay = delay; }
    public int getDelay(){ return this.delay; }

//    public void setStatBonuses(List<Integer> statBonuses){ this.statBonuses = statBonuses; }
//    public List<Integer> getStatBonuses(){ return this.statBonuses; }

}
