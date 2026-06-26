package com.eccarrascon.structurecredits.registry;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

import java.util.Set;

public class KeyMapRegistry {
    private static KeyMapRegistry instance;

    private final KeyMapping deactivateMsgKeyMapping;
    private final KeyMapping showAgainMsgKeyMapping;
    private final KeyMapping dontShowMsgKeyMapping;

    private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath("structurecredits", "keys")
    );

    private KeyMapRegistry() {
        deactivateMsgKeyMapping = new KeyMapping(
                "key.structurecredits.deactivate_key",
                InputConstants.Type.KEYSYM,
                -1,
                CATEGORY
        );

        showAgainMsgKeyMapping = new KeyMapping(
                "key.structurecredits.show_again_key",
                InputConstants.Type.KEYSYM,
                -1,
                CATEGORY
        );

        dontShowMsgKeyMapping = new KeyMapping(
                "key.structurecredits.dont_show_key",
                InputConstants.Type.KEYSYM,
                -1,
                CATEGORY
        );
    }

    public static KeyMapRegistry getInstance() {
        if (instance == null) {
            instance = new KeyMapRegistry();
        }
        return instance;
    }

    public KeyMapping getDeactivateMsgKeyMapping() {
        return deactivateMsgKeyMapping;
    }

    public KeyMapping getShowAgainMsgKeyMapping() {
        return showAgainMsgKeyMapping;
    }

    public KeyMapping getDontShowMsgKeyMapping() {
        return dontShowMsgKeyMapping;
    }

    public Set<KeyMapping> getKeys() {
        return Set.of(deactivateMsgKeyMapping, showAgainMsgKeyMapping, dontShowMsgKeyMapping);
    }
}

