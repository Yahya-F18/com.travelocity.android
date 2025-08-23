package com.expedia.bookings.launch.referral;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ShortJourneyViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/launch/referral/NextPageType;", "", "<init>", "(Ljava/lang/String;I)V", "SIGN_IN_LAUNCHER", "ONBOARDING_FLOW", "INVITE_FRIEND", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NextPageType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NextPageType[] $VALUES;
    public static final NextPageType SIGN_IN_LAUNCHER = new NextPageType("SIGN_IN_LAUNCHER", 0);
    public static final NextPageType ONBOARDING_FLOW = new NextPageType("ONBOARDING_FLOW", 1);
    public static final NextPageType INVITE_FRIEND = new NextPageType("INVITE_FRIEND", 2);

    private static final /* synthetic */ NextPageType[] $values() {
        return new NextPageType[]{SIGN_IN_LAUNCHER, ONBOARDING_FLOW, INVITE_FRIEND};
    }

    static {
        NextPageType[] nextPageTypeArr$values = $values();
        $VALUES = nextPageTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(nextPageTypeArr$values);
    }

    private NextPageType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<NextPageType> getEntries() {
        return $ENTRIES;
    }

    public static NextPageType valueOf(String str) {
        return (NextPageType) Enum.valueOf(NextPageType.class, str);
    }

    public static NextPageType[] values() {
        return (NextPageType[]) $VALUES.clone();
    }
}
