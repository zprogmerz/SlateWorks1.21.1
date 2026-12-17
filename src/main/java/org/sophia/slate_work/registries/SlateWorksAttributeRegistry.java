package org.sophia.slate_work.registries;

import net.minecraft.entity.attribute.ClampedEntityAttribute;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

import static org.sophia.slate_work.Slate_work.MOD_ID;

public class SlateWorksAttributeRegistry {
    private static boolean initialized = false;

    public static RegistryEntry<EntityAttribute> WHISPERING;
    public static RegistryEntry<EntityAttribute> WHISPERING_HEXTENDED;

    public static void init() {
        if (initialized) return;
        initialized = true;

        WHISPERING = Registry.registerReference(
                Registries.ATTRIBUTE,
                Identifier.of(MOD_ID, "whispering"),
                new ClampedEntityAttribute(MOD_ID + ".attributes.whispering", 0, 0, 1).setTracked(true)
        );

        WHISPERING_HEXTENDED = Registry.registerReference(
                Registries.ATTRIBUTE,
                Identifier.of(MOD_ID, "whispering_hextended"),
                new ClampedEntityAttribute(MOD_ID + ".attributes.whispering", 0, 0, 1).setTracked(true)
        );
    }
}
