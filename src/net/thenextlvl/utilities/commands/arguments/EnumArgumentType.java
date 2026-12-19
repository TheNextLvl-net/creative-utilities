package net.thenextlvl.utilities.commands.arguments;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import io.papermc.paper.command.brigadier.MessageComponentSerializer;
import io.papermc.paper.command.brigadier.argument.CustomArgumentType;
import net.kyori.adventure.text.Component;
import net.thenextlvl.utilities.commands.arguments.codecs.EnumStringCodec;
import org.jetbrains.annotations.Contract;

import java.util.Arrays;
import java.util.concurrent.CompletableFuture;

public final class EnumArgumentType<E extends Enum<E>> implements CustomArgumentType<E, String> {
    private final Class<E> enumClass;
    private final EnumStringCodec codec;

    private EnumArgumentType(final Class<E> enumClass, final EnumStringCodec codec) {
        this.enumClass = enumClass;
        this.codec = codec;
    }

    @Contract(value = "_, _ -> new", pure = true)
    public static <E extends Enum<E>> EnumArgumentType<E> of(final Class<E> enumClass, final EnumStringCodec codec) {
        return new EnumArgumentType<>(enumClass, codec);
    }

    @Override
    public E parse(final StringReader reader) throws CommandSyntaxException {
        final var type = getNativeType().parse(reader);
        try {
            return codec.fromString(enumClass, type);
        } catch (final IllegalArgumentException ignore) {
            final var message = MessageComponentSerializer.message().serialize(
                    Component.text("No such enum constant: " + type)
            );
            throw new SimpleCommandExceptionType(message).createWithContext(reader);
        }
    }

    @Override
    public <S> CompletableFuture<Suggestions> listSuggestions(final CommandContext<S> context, final SuggestionsBuilder builder) {
        Arrays.stream(enumClass.getEnumConstants())
                .map(codec::toString)
                .map(StringArgumentType::escapeIfRequired)
                .filter(s -> s.contains(builder.getRemaining()))
                .forEach(builder::suggest);
        return builder.buildFuture();
    }

    @Override
    public ArgumentType<String> getNativeType() {
        return StringArgumentType.string();
    }
}
