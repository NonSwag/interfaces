import org.jspecify.annotations.NullMarked;

@NullMarked
module net.thenextlvl.interfaces {
    exports net.thenextlvl.interfaces.reader;
    exports net.thenextlvl.interfaces;

    requires com.google.common;
    requires com.google.errorprone.annotations;
    requires com.google.gson;
    requires net.kyori.adventure.api;
    requires net.kyori.adventure.text.logger.slf4j;
    requires net.kyori.adventure.text.minimessage;
    requires org.slf4j;
    requires paper.api;

    requires static org.jetbrains.annotations;
    requires static org.jspecify;
}
