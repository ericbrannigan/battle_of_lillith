package io.github.ericbrannigan.battle_of_lilith.game;

public interface Item {
    void setId(String id);
    String getId();

    void setName(String name);
    String getName();

    void setDescription(String description);
    String getDescription();

    String getType();
    void setType(String type);
}
