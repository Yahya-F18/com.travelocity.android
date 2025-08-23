package com.expedia.profile.account;

import com.expedia.bookings.androidcommon.performance.ComponentId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AccountHomeComponentId.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0003\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/profile/account/AccountHomeComponentId;", "Lcom/expedia/bookings/androidcommon/performance/ComponentId;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "LOYALTY_ACCOUNT_SUMMARY", "ACCOUNT_DASHBOARD", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class AccountHomeComponentId implements ComponentId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AccountHomeComponentId[] $VALUES;

    @NotNull
    private final String id;
    public static final AccountHomeComponentId LOYALTY_ACCOUNT_SUMMARY = new AccountHomeComponentId("LOYALTY_ACCOUNT_SUMMARY", 0, "loyalty_account_summary");
    public static final AccountHomeComponentId ACCOUNT_DASHBOARD = new AccountHomeComponentId("ACCOUNT_DASHBOARD", 1, "universal_profile_dashboard");

    private static final /* synthetic */ AccountHomeComponentId[] $values() {
        return new AccountHomeComponentId[]{LOYALTY_ACCOUNT_SUMMARY, ACCOUNT_DASHBOARD};
    }

    static {
        AccountHomeComponentId[] accountHomeComponentIdArr$values = $values();
        $VALUES = accountHomeComponentIdArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(accountHomeComponentIdArr$values);
    }

    private AccountHomeComponentId(String str, int i14, String str2) {
        this.id = str2;
    }

    @NotNull
    public static EnumEntries<AccountHomeComponentId> getEntries() {
        return $ENTRIES;
    }

    public static AccountHomeComponentId valueOf(String str) {
        return (AccountHomeComponentId) Enum.valueOf(AccountHomeComponentId.class, str);
    }

    public static AccountHomeComponentId[] values() {
        return (AccountHomeComponentId[]) $VALUES.clone();
    }

    @Override // com.expedia.bookings.androidcommon.performance.ComponentId
    @NotNull
    /* renamed from: id, reason: from getter */
    public String getId() {
        return this.id;
    }
}
