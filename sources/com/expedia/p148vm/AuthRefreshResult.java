package com.expedia.p148vm;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AuthRefresher.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/vm/AuthRefreshResult;", "", "<init>", "(Ljava/lang/String;I)V", "USER_UNAUTHENTICATED", "USER_AUTHENTICATED", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class AuthRefreshResult {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AuthRefreshResult[] $VALUES;
    public static final AuthRefreshResult USER_UNAUTHENTICATED = new AuthRefreshResult("USER_UNAUTHENTICATED", 0);
    public static final AuthRefreshResult USER_AUTHENTICATED = new AuthRefreshResult("USER_AUTHENTICATED", 1);

    private static final /* synthetic */ AuthRefreshResult[] $values() {
        return new AuthRefreshResult[]{USER_UNAUTHENTICATED, USER_AUTHENTICATED};
    }

    static {
        AuthRefreshResult[] authRefreshResultArr$values = $values();
        $VALUES = authRefreshResultArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(authRefreshResultArr$values);
    }

    private AuthRefreshResult(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<AuthRefreshResult> getEntries() {
        return $ENTRIES;
    }

    public static AuthRefreshResult valueOf(String str) {
        return (AuthRefreshResult) Enum.valueOf(AuthRefreshResult.class, str);
    }

    public static AuthRefreshResult[] values() {
        return (AuthRefreshResult[]) $VALUES.clone();
    }
}
