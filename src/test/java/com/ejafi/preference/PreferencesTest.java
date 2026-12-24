package com.ejafi.preference;

import static org.assertj.core.api.Assertions.assertThat;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class PreferencesTest {
    private final Preferences preferences = new PreferencesFaker().generate();

    @Test
    void codec_readsSamePreferences_whenValuesAreInRange() {
        Tag encoded = encode(preferences);

        assertThat(Preferences.CODEC.parse(NbtOps.INSTANCE, encoded).result()).contains(preferences);
    }

    @ParameterizedTest
    @CsvSource({
        "placement, light_threshold, -1",
        "placement, light_threshold, 16",
        "placement, spacing, 0",
        "placement, spacing, 17",
        "crafting, coal_reserve, -1",
        "crafting, coal_reserve, 65",
        "crafting, stick_reserve, -1",
        "crafting, stick_reserve, 65"
    })
    void codec_rejectsPreferences_whenValueIsOutOfRange(String section, String key, int value) {
        CompoundTag encoded = encode(preferences);
        encoded.getCompound(section).putInt(key, value);

        assertThat(Preferences.CODEC.parse(NbtOps.INSTANCE, encoded).result()).isEmpty();
    }

    private static CompoundTag encode(Preferences preferences) {
        return (CompoundTag)
                Preferences.CODEC.encodeStart(NbtOps.INSTANCE, preferences).getOrThrow();
    }
}
