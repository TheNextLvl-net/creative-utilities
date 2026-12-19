package net.thenextlvl.utilities.commands.brigadier;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import net.thenextlvl.utilities.UtilitiesPlugin;
import net.thenextlvl.utilities.utils.Commands.Command;
import org.jspecify.annotations.Nullable;


public abstract class BrigadierCommand {
    public final UtilitiesPlugin plugin;

    private final @Nullable String permission;
    private final String name;

    protected BrigadierCommand(final UtilitiesPlugin plugin, final Command command, @Nullable final String permission) {
        this.plugin = plugin;
        this.permission = permission;
        this.name = command.name();
    }

    protected LiteralArgumentBuilder<CommandSourceStack> create() {
        return Commands.literal(name).requires(this::canUse);
    }

    protected boolean canUse(final CommandSourceStack source) {
        return permission == null || source.getSender().hasPermission(permission);
    }
}
