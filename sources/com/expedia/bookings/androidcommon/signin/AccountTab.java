package com.expedia.bookings.androidcommon.signin;

import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AccountTab.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/signin/AccountTab;", "", "<init>", "(Ljava/lang/String;I)V", OneKeyLoyaltyFragment.SIGN_IN, OneKeyLoyaltyFragment.CREATE_ACCOUNT, "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AccountTab {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AccountTab[] $VALUES;
    public static final AccountTab SIGN_IN = new AccountTab(OneKeyLoyaltyFragment.SIGN_IN, 0);
    public static final AccountTab CREATE_ACCOUNT = new AccountTab(OneKeyLoyaltyFragment.CREATE_ACCOUNT, 1);

    private static final /* synthetic */ AccountTab[] $values() {
        return new AccountTab[]{SIGN_IN, CREATE_ACCOUNT};
    }

    static {
        AccountTab[] accountTabArr$values = $values();
        $VALUES = accountTabArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(accountTabArr$values);
    }

    private AccountTab(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<AccountTab> getEntries() {
        return $ENTRIES;
    }

    public static AccountTab valueOf(String str) {
        return (AccountTab) Enum.valueOf(AccountTab.class, str);
    }

    public static AccountTab[] values() {
        return (AccountTab[]) $VALUES.clone();
    }
}
