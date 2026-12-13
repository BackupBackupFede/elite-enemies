package net.emeraude.eliteenemies.compat;

import com.mojang.brigadier.suggestion.SuggestionProvider;
import java.util.Collection;
import java.util.function.Function;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.server.MinecraftServer;

/** Server-computed tab completion. Up to 26.3: a plain SuggestionProvider. */
public final class Suggest {
    private Suggest() {}

    public static SuggestionProvider<CommandSourceStack> fromServer(Function<MinecraftServer, Collection<String>> names) {
        return (ctx, builder) -> SharedSuggestionProvider.suggest(names.apply(ctx.getSource().getServer()), builder);
    }
}
