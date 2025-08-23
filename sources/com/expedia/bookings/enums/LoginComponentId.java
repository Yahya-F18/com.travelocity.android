package com.expedia.bookings.enums;

import com.expedia.bookings.androidcommon.performance.ComponentId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LoginComponentId.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0003\u001a\u00020\u0004H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/enums/LoginComponentId;", "Lcom/expedia/bookings/androidcommon/performance/ComponentId;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "UNIVERSAL_LOGIN", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LoginComponentId implements ComponentId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LoginComponentId[] $VALUES;
    public static final LoginComponentId UNIVERSAL_LOGIN = new LoginComponentId("UNIVERSAL_LOGIN", 0, "universal_login");

    @NotNull
    private final String id;

    private static final /* synthetic */ LoginComponentId[] $values() {
        return new LoginComponentId[]{UNIVERSAL_LOGIN};
    }

    static {
        LoginComponentId[] loginComponentIdArr$values = $values();
        $VALUES = loginComponentIdArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(loginComponentIdArr$values);
    }

    private LoginComponentId(String str, int i14, String str2) {
        this.id = str2;
    }

    @NotNull
    public static EnumEntries<LoginComponentId> getEntries() {
        return $ENTRIES;
    }

    public static LoginComponentId valueOf(String str) {
        return (LoginComponentId) Enum.valueOf(LoginComponentId.class, str);
    }

    public static LoginComponentId[] values() {
        return (LoginComponentId[]) $VALUES.clone();
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Override // com.expedia.bookings.androidcommon.performance.ComponentId
    @NotNull
    /* renamed from: id */
    public String getId() {
        return this.id;
    }
}
