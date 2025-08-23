package com.expedia.bookings.launch.referral;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ShortJourneyViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/launch/referral/ShortJourneyContentType;", "", "<init>", "(Ljava/lang/String;I)V", ShortJourneyConstants.SHORT_JOURNEY_PAGE_LANDING, ShortJourneyConstants.SHORT_JOURNEY_PAGE_CONFIRMATION, "ERROR_INVALID_POS", "ERROR_EXISTING_MEMBER", "HOME", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ShortJourneyContentType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ShortJourneyContentType[] $VALUES;
    public static final ShortJourneyContentType LANDING = new ShortJourneyContentType(ShortJourneyConstants.SHORT_JOURNEY_PAGE_LANDING, 0);
    public static final ShortJourneyContentType CONFIRMATION = new ShortJourneyContentType(ShortJourneyConstants.SHORT_JOURNEY_PAGE_CONFIRMATION, 1);
    public static final ShortJourneyContentType ERROR_INVALID_POS = new ShortJourneyContentType("ERROR_INVALID_POS", 2);
    public static final ShortJourneyContentType ERROR_EXISTING_MEMBER = new ShortJourneyContentType("ERROR_EXISTING_MEMBER", 3);
    public static final ShortJourneyContentType HOME = new ShortJourneyContentType("HOME", 4);

    private static final /* synthetic */ ShortJourneyContentType[] $values() {
        return new ShortJourneyContentType[]{LANDING, CONFIRMATION, ERROR_INVALID_POS, ERROR_EXISTING_MEMBER, HOME};
    }

    static {
        ShortJourneyContentType[] shortJourneyContentTypeArr$values = $values();
        $VALUES = shortJourneyContentTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(shortJourneyContentTypeArr$values);
    }

    private ShortJourneyContentType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ShortJourneyContentType> getEntries() {
        return $ENTRIES;
    }

    public static ShortJourneyContentType valueOf(String str) {
        return (ShortJourneyContentType) Enum.valueOf(ShortJourneyContentType.class, str);
    }

    public static ShortJourneyContentType[] values() {
        return (ShortJourneyContentType[]) $VALUES.clone();
    }
}
