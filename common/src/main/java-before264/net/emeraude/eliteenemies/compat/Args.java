package net.emeraude.eliteenemies.compat;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.LongArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;

/** Command argument types. Up to 26.3 the plain Brigadier ones are fine. */
public final class Args {
    private Args() {}

    public static ArgumentType<String> word() { return StringArgumentType.word(); }
    public static ArgumentType<String> greedyString() { return StringArgumentType.greedyString(); }
    public static ArgumentType<Long> longArg(long min) { return LongArgumentType.longArg(min); }
    public static String getString(CommandContext<?> ctx, String name) { return StringArgumentType.getString(ctx, name); }
    public static long getLong(CommandContext<?> ctx, String name) { return LongArgumentType.getLong(ctx, name); }
}
