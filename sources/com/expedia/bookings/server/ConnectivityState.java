package com.expedia.bookings.server;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: NetworkConnectivityDispatcher.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/server/ConnectivityState;", "", "<init>", "(Ljava/lang/String;I)V", "ONLINE", "OFFLINE", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ConnectivityState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ConnectivityState[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final ConnectivityState ONLINE = new ConnectivityState("ONLINE", 0);
    public static final ConnectivityState OFFLINE = new ConnectivityState("OFFLINE", 1);

    /* compiled from: NetworkConnectivityDispatcher.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/server/ConnectivityState$Companion;", "", "<init>", "()V", "getConnectivityState", "Lcom/expedia/bookings/server/ConnectivityState;", "isOnline", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ConnectivityState getConnectivityState(boolean isOnline) {
            return isOnline ? ConnectivityState.ONLINE : ConnectivityState.OFFLINE;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ ConnectivityState[] $values() {
        return new ConnectivityState[]{ONLINE, OFFLINE};
    }

    static {
        ConnectivityState[] connectivityStateArr$values = $values();
        $VALUES = connectivityStateArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(connectivityStateArr$values);
        INSTANCE = new Companion(null);
    }

    private ConnectivityState(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ConnectivityState> getEntries() {
        return $ENTRIES;
    }

    public static ConnectivityState valueOf(String str) {
        return (ConnectivityState) Enum.valueOf(ConnectivityState.class, str);
    }

    public static ConnectivityState[] values() {
        return (ConnectivityState[]) $VALUES.clone();
    }
}
