```java
package dev.seishiro.returnbydeath;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;

public final class ReturnByDeathClient implements ClientModInitializer {

    private static final Identifier SOUND_ID =
            Identifier.fromNamespaceAndPath("return_by_death", "return_by_death");

    private static LocalPlayer previousPlayer;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {

            LocalPlayer currentPlayer = client.player;

            if (previousPlayer != null
                    && currentPlayer != null
                    && currentPlayer != previousPlayer) {

                SoundEvent sound = SoundEvent.of(SOUND_ID);

                client.getSoundManager().play(
                        SimpleSoundInstance.forLocalAmbience(sound, 1.0F, 1.0F)
                );
            }

            previousPlayer = currentPlayer;
        });
    }
}
```
