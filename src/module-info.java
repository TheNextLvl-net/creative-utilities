import org.jspecify.annotations.NullMarked;

@NullMarked
module creative.utilities.main {
    requires brigadier;
    requires bstats.bukkit;
    requires com.google.common;
    requires com.google.gson;
    requires core.files;
    requires dev.faststats.bukkit;
    requires dev.faststats;
    requires net.kyori.adventure.key;
    requires net.kyori.adventure.text.minimessage;
    requires net.thenextlvl.i18n;
    requires net.thenextlvl.interfaces;
    requires net.thenextlvl.version.modrinth.paper;
    requires net.thenextlvl.version;
    requires paper.api;

    requires static org.jetbrains.annotations;
    requires static org.jspecify;
}
