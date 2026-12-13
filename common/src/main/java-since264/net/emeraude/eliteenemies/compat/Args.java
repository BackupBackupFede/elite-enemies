package net.emeraude.eliteenemies.compat;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.arguments.LongArgument;
import net.minecraft.commands.arguments.StringArgument;

/**
 * Command argument types. 26.4+ serialises the command tree and refuses raw Brigadier types
 * ("Invalid argument type: string()"): use Minecraft's wrappers.
 */
public final class Args {
    private Args() {}

    public static ArgumentType<String> word() { return StringArgument.word(); }
    public static ArgumentType<String> greedyString() { return StringArgument.greedyString(); }
    public static ArgumentType<Long> longArg(long min) { return LongArgument.longArg(min); }
    public static String getString(CommandContext<?> ctx, String name) { return StringArgument.getString(ctx, name); }
    public static long getLong(CommandContext<?> ctx, String name) { return LongArgument.getLong(ctx, name); }
}
