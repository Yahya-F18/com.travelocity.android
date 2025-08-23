package com.expedia.bookings.tnl;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TnlSDKInitializationStateHolder.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0003\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0015\b\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/tnl/InitializedState;", "", "throwable", "", "<init>", "(Ljava/lang/String;ILjava/lang/Throwable;)V", "getThrowable", "()Ljava/lang/Throwable;", "setThrowable", "(Ljava/lang/Throwable;)V", "LOADING", "DEFAULT_VALUES_INITIALIZED", "CACHE_INITIALIZED", "CACHE_INITIALIZATION_FAILED", "NETWORK_DATA_RECEIVED", "NETWORK_DATA_FETCH_FAILED", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class InitializedState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InitializedState[] $VALUES;
    private Throwable throwable;
    public static final InitializedState LOADING = new InitializedState("LOADING", 0, null, 1, null);
    public static final InitializedState DEFAULT_VALUES_INITIALIZED = new InitializedState("DEFAULT_VALUES_INITIALIZED", 1, null, 1, null);
    public static final InitializedState CACHE_INITIALIZED = new InitializedState("CACHE_INITIALIZED", 2, null, 1, null);
    public static final InitializedState CACHE_INITIALIZATION_FAILED = new InitializedState("CACHE_INITIALIZATION_FAILED", 3, null, 1, null);
    public static final InitializedState NETWORK_DATA_RECEIVED = new InitializedState("NETWORK_DATA_RECEIVED", 4, null, 1, null);
    public static final InitializedState NETWORK_DATA_FETCH_FAILED = new InitializedState("NETWORK_DATA_FETCH_FAILED", 5, null, 1, null);

    private static final /* synthetic */ InitializedState[] $values() {
        return new InitializedState[]{LOADING, DEFAULT_VALUES_INITIALIZED, CACHE_INITIALIZED, CACHE_INITIALIZATION_FAILED, NETWORK_DATA_RECEIVED, NETWORK_DATA_FETCH_FAILED};
    }

    static {
        InitializedState[] initializedStateArr$values = $values();
        $VALUES = initializedStateArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(initializedStateArr$values);
    }

    private InitializedState(String str, int i14, Throwable th4) {
        this.throwable = th4;
    }

    @NotNull
    public static EnumEntries<InitializedState> getEntries() {
        return $ENTRIES;
    }

    public static InitializedState valueOf(String str) {
        return (InitializedState) Enum.valueOf(InitializedState.class, str);
    }

    public static InitializedState[] values() {
        return (InitializedState[]) $VALUES.clone();
    }

    public final Throwable getThrowable() {
        return this.throwable;
    }

    public final void setThrowable(Throwable th4) {
        this.throwable = th4;
    }

    public /* synthetic */ InitializedState(String str, int i14, Throwable th4, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i14, (i15 & 1) != 0 ? null : th4);
    }
}
