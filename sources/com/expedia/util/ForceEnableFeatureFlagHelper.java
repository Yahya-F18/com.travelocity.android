package com.expedia.util;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ForceEnableFeatureFlagHelper.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0002\u0010\u0011B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ \u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/util/ForceEnableFeatureFlagHelper;", "", "persistenceProvider", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;)V", "handleForceOverride", "", "isEnabled", "", "flag", "", "execute", "command", "Lcom/expedia/util/ForceEnableFeatureFlagHelper$Command;", "setKey", "Command", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ForceEnableFeatureFlagHelper {

    @NotNull
    private static final String OFF_STRING_SET_KEY = "remoteFeatures-localOverride-Off";

    @NotNull
    private static final String ON_STRING_SET_KEY = "remoteFeatures-localOverride-On";

    @NotNull
    private final PersistenceProvider persistenceProvider;
    public static final int $stable = 8;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ForceEnableFeatureFlagHelper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/util/ForceEnableFeatureFlagHelper$Command;", "", "<init>", "(Ljava/lang/String;I)V", "ADD", "REMOVE", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Command {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Command[] $VALUES;
        public static final Command ADD = new Command("ADD", 0);
        public static final Command REMOVE = new Command("REMOVE", 1);

        private static final /* synthetic */ Command[] $values() {
            return new Command[]{ADD, REMOVE};
        }

        static {
            Command[] commandArr$values = $values();
            $VALUES = commandArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(commandArr$values);
        }

        private Command(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<Command> getEntries() {
            return $ENTRIES;
        }

        public static Command valueOf(String str) {
            return (Command) Enum.valueOf(Command.class, str);
        }

        public static Command[] values() {
            return (Command[]) $VALUES.clone();
        }
    }

    public ForceEnableFeatureFlagHelper(@NotNull PersistenceProvider persistenceProvider) {
        Intrinsics.checkNotNullParameter(persistenceProvider, "persistenceProvider");
        this.persistenceProvider = persistenceProvider;
    }

    private final void execute(Command command, String flag, String setKey) {
        Set<String> stringSet = this.persistenceProvider.getStringSet(setKey, new HashSet());
        if (stringSet == null) {
            stringSet = new HashSet<>();
        }
        if (command == Command.ADD) {
            stringSet.add(flag);
        } else {
            stringSet.remove(flag);
        }
        this.persistenceProvider.putStringSet(setKey, stringSet);
    }

    public final void handleForceOverride(boolean isEnabled, @NotNull String flag) {
        Intrinsics.checkNotNullParameter(flag, "flag");
        if (isEnabled) {
            execute(Command.ADD, flag, ON_STRING_SET_KEY);
            execute(Command.REMOVE, flag, OFF_STRING_SET_KEY);
        } else {
            execute(Command.ADD, flag, OFF_STRING_SET_KEY);
            execute(Command.REMOVE, flag, ON_STRING_SET_KEY);
        }
    }
}
