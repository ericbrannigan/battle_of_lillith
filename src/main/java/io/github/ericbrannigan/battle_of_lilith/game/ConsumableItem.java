package io.github.ericbrannigan.battle_of_lilith.game;


import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.ericbrannigan.battle_of_lilith.game.Enums.Ailments;
import io.github.ericbrannigan.battle_of_lilith.game.Enums.Attribute;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true)

@JsonSubTypes({
        @JsonSubTypes.Type(value = DotItem.class, name = "dot"),
        @JsonSubTypes.Type(value = PotionItem.class, name = "potion")
})

public abstract class ConsumableItem implements Item {
    private String id;
    private String name;
    private String description;
    private String type;
    private String selfOrOthers;
    private Attribute attribute;
    private int effectTurnDuration;
    private Ailments ailment;

    public ConsumableItem(){};

    public void setId(String id){ this.id = id; }
    public String getId(){ return this.id; }

    public void setName(String name) {this.name = name;}
    public String getName(){ return this.name; }

    public void setDescription(String description){
        this.description = description;
    }
    public String getDescription(){ return this.description; }

    public void setType(String type){ this.type = type; }
    public String getType(){ return this.type; }

    public void setSelfOrOthers(String selfOrOthers){ this.selfOrOthers = selfOrOthers; }
    public String getSelfOrOthers(){ return this.selfOrOthers; }

    public void setAttribute(Attribute attribute){
        this.attribute = attribute;
    }
    public Attribute getAttribute(){
        return this.attribute;
    }

    public void setEffectTurnDuration(int effectTurnDuration){
        this.effectTurnDuration = effectTurnDuration;
    }
    public int getEffectTurnDuration(){
        return this.effectTurnDuration;
    }
}
