package me.zephi.whiskey.api.command.impl;

import com.google.common.collect.Lists;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import me.zephi.whiskey.api.command.CommandHandle;
import me.zephi.whiskey.api.command.CommandStatus;
import me.zephi.whiskey.api.command.SenderType;

import java.util.Arrays;
import java.util.List;

@Setter
@Getter
public abstract class XCommand {
    private final String[] aliases;
    private String description = "A simple XCommand";
    private String usage = "/<command>";
    private String permission = null;
    @Setter(AccessLevel.NONE)
    private SenderType[] senderTypes = new SenderType[]{ SenderType.CONSOLE, SenderType.PLAYER };

    private final List<XCommand> commands = Lists.newArrayList();

    public XCommand(String[] aliases, String description, String usage, String permission, SenderType... senderTypes) {
        if (aliases.length < 1)
            throw new RuntimeException("Command needs to contain at least one alias");

        this.aliases = aliases;
        this.description = description;
        this.usage = usage;
        this.permission = permission;
        this.senderTypes = senderTypes;
    }

    public XCommand(String[] aliases) {
        if (aliases.length < 1)
            throw new RuntimeException("Command needs to contain at least one alias");

        this.aliases = aliases;
    }

    public XCommand(String mainAlias, String... secondaryAliases) {
        int aliasesLength = 1;

        if (secondaryAliases != null)
            aliasesLength += secondaryAliases.length;

        this.aliases = new String[aliasesLength];

        this.aliases[0] = mainAlias;

        if (secondaryAliases != null)
            for (int i = 0; i < secondaryAliases.length; i++)
                this.aliases[i + 1] = secondaryAliases[i];
    }

    public String getMainAlias() {
        return aliases[0];
    }

    public String[] getSecondaryAliases() {
        if (aliases.length < 2)
            return new String[0];

        return Arrays.copyOfRange(aliases, 1, aliases.length);
    }

    public boolean hasAlias(String alias) {
        return Arrays.asList(aliases).contains(alias);
    }

    public void setSenderTypes(SenderType... senderTypes) {
        this.senderTypes = senderTypes;
    }

    public XCommandExecutor getCommand(String queryLabel, String queryArgs) {
        if (queryArgs.isEmpty())
            return new XCommandExecutor(this, queryLabel, new String[0]);

        int index = queryArgs.indexOf(' ');
        String tempArgs = index == -1 ? "" : queryArgs.substring(index);

        String alias = queryArgs.replace(tempArgs, "");
        String args = tempArgs.substring(Math.min(tempArgs.length(), 1));

        return commands.stream()
                .filter((c) -> c.hasAlias(alias))
                .map((c) -> c.getCommand(queryLabel + " " + alias, args))
                .findFirst()
                .orElse(new XCommandExecutor(this, queryLabel, queryArgs.split(" ")));
    }

    public void registerCommand(XCommand command) {
        commands.add(command);
    }

    public abstract CommandStatus onCommand(CommandHandle handle);
}
