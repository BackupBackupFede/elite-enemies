package net.emeraude.eliteenemies.compat;

import com.mojang.brigadier.suggestion.SuggestionProvider;
import java.util.Collection;
import java.util.function.Function;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.commands.suggestions.SuggestionProviders;
import net.minecraft.server.MinecraftServer;

/**
 * Server-computed tab completion. 26.4+ serialises the command tree: a custom provider must be a
 * ServerOnlyCustomSuggestion (the client asks the server), and SharedSuggestionProvider is gone.
 */
public final class Suggest {
    private Suggest() {}

    public static SuggestionProvider<CommandSourceStack> fromServer(Function<MinecraftServer, Collection<String>> names) {
        return SuggestionProviders.serverOnly((server, ctx, builder) -> SuggestionContext.suggest(names.apply(server), builder));
    }
}
