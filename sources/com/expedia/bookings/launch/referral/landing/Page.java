package com.expedia.bookings.launch.referral.landing;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LandingFriendViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/launch/referral/landing/Page;", "", "<init>", "(Ljava/lang/String;I)V", "LOADING", "FRIEND_LANDING", "CONFIRMATION_PAGE", "INVALID_POS_ERROR", "EXISTING_USERS_ONLY_ERROR", "NETWORK_ERROR", "API_ERROR", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class Page {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Page[] $VALUES;
    public static final Page LOADING = new Page("LOADING", 0);
    public static final Page FRIEND_LANDING = new Page("FRIEND_LANDING", 1);
    public static final Page CONFIRMATION_PAGE = new Page("CONFIRMATION_PAGE", 2);
    public static final Page INVALID_POS_ERROR = new Page("INVALID_POS_ERROR", 3);
    public static final Page EXISTING_USERS_ONLY_ERROR = new Page("EXISTING_USERS_ONLY_ERROR", 4);
    public static final Page NETWORK_ERROR = new Page("NETWORK_ERROR", 5);
    public static final Page API_ERROR = new Page("API_ERROR", 6);

    private static final /* synthetic */ Page[] $values() {
        return new Page[]{LOADING, FRIEND_LANDING, CONFIRMATION_PAGE, INVALID_POS_ERROR, EXISTING_USERS_ONLY_ERROR, NETWORK_ERROR, API_ERROR};
    }

    static {
        Page[] pageArr$values = $values();
        $VALUES = pageArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(pageArr$values);
    }

    private Page(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<Page> getEntries() {
        return $ENTRIES;
    }

    public static Page valueOf(String str) {
        return (Page) Enum.valueOf(Page.class, str);
    }

    public static Page[] values() {
        return (Page[]) $VALUES.clone();
    }
}
