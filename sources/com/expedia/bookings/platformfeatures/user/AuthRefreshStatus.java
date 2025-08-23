package com.expedia.bookings.platformfeatures.user;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AuthRefreshStatus.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/user/AuthRefreshStatus;", "", "<init>", "(Ljava/lang/String;I)V", "SYSTEM_PASSWORD_RESET", "USER_PASSWORD_RESET", "AUTH_ERROR", "NON_AUTH_ERROR", "OK", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AuthRefreshStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AuthRefreshStatus[] $VALUES;
    public static final AuthRefreshStatus SYSTEM_PASSWORD_RESET = new AuthRefreshStatus("SYSTEM_PASSWORD_RESET", 0);
    public static final AuthRefreshStatus USER_PASSWORD_RESET = new AuthRefreshStatus("USER_PASSWORD_RESET", 1);
    public static final AuthRefreshStatus AUTH_ERROR = new AuthRefreshStatus("AUTH_ERROR", 2);
    public static final AuthRefreshStatus NON_AUTH_ERROR = new AuthRefreshStatus("NON_AUTH_ERROR", 3);

    /* renamed from: OK */
    public static final AuthRefreshStatus f48940OK = new AuthRefreshStatus("OK", 4);

    private static final /* synthetic */ AuthRefreshStatus[] $values() {
        return new AuthRefreshStatus[]{SYSTEM_PASSWORD_RESET, USER_PASSWORD_RESET, AUTH_ERROR, NON_AUTH_ERROR, f48940OK};
    }

    static {
        AuthRefreshStatus[] authRefreshStatusArr$values = $values();
        $VALUES = authRefreshStatusArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(authRefreshStatusArr$values);
    }

    private AuthRefreshStatus(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<AuthRefreshStatus> getEntries() {
        return $ENTRIES;
    }

    public static AuthRefreshStatus valueOf(String str) {
        return (AuthRefreshStatus) Enum.valueOf(AuthRefreshStatus.class, str);
    }

    public static AuthRefreshStatus[] values() {
        return (AuthRefreshStatus[]) $VALUES.clone();
    }
}
