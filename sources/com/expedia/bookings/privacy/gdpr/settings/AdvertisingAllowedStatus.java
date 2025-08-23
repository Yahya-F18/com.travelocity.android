package com.expedia.bookings.privacy.gdpr.settings;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AdvertisingAllowedStatus.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/privacy/gdpr/settings/AdvertisingAllowedStatus;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_APPLICABLE", "ALLOWED", "NOT_ALLOWED", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AdvertisingAllowedStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AdvertisingAllowedStatus[] $VALUES;
    public static final AdvertisingAllowedStatus NOT_APPLICABLE = new AdvertisingAllowedStatus("NOT_APPLICABLE", 0);
    public static final AdvertisingAllowedStatus ALLOWED = new AdvertisingAllowedStatus("ALLOWED", 1);
    public static final AdvertisingAllowedStatus NOT_ALLOWED = new AdvertisingAllowedStatus("NOT_ALLOWED", 2);

    private static final /* synthetic */ AdvertisingAllowedStatus[] $values() {
        return new AdvertisingAllowedStatus[]{NOT_APPLICABLE, ALLOWED, NOT_ALLOWED};
    }

    static {
        AdvertisingAllowedStatus[] advertisingAllowedStatusArr$values = $values();
        $VALUES = advertisingAllowedStatusArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(advertisingAllowedStatusArr$values);
    }

    private AdvertisingAllowedStatus(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<AdvertisingAllowedStatus> getEntries() {
        return $ENTRIES;
    }

    public static AdvertisingAllowedStatus valueOf(String str) {
        return (AdvertisingAllowedStatus) Enum.valueOf(AdvertisingAllowedStatus.class, str);
    }

    public static AdvertisingAllowedStatus[] values() {
        return (AdvertisingAllowedStatus[]) $VALUES.clone();
    }
}
