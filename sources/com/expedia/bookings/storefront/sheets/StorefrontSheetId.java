package com.expedia.bookings.storefront.sheets;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: StorefrontSheetItem.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/storefront/sheets/StorefrontSheetId;", "", "<init>", "(Ljava/lang/String;I)V", "LOADING_SHEET", "LATEST_TRIP_REVIEW_COLLECTION_SHEET", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class StorefrontSheetId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StorefrontSheetId[] $VALUES;
    public static final StorefrontSheetId LOADING_SHEET = new StorefrontSheetId("LOADING_SHEET", 0);
    public static final StorefrontSheetId LATEST_TRIP_REVIEW_COLLECTION_SHEET = new StorefrontSheetId("LATEST_TRIP_REVIEW_COLLECTION_SHEET", 1);

    private static final /* synthetic */ StorefrontSheetId[] $values() {
        return new StorefrontSheetId[]{LOADING_SHEET, LATEST_TRIP_REVIEW_COLLECTION_SHEET};
    }

    static {
        StorefrontSheetId[] storefrontSheetIdArr$values = $values();
        $VALUES = storefrontSheetIdArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(storefrontSheetIdArr$values);
    }

    private StorefrontSheetId(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<StorefrontSheetId> getEntries() {
        return $ENTRIES;
    }

    public static StorefrontSheetId valueOf(String str) {
        return (StorefrontSheetId) Enum.valueOf(StorefrontSheetId.class, str);
    }

    public static StorefrontSheetId[] values() {
        return (StorefrontSheetId[]) $VALUES.clone();
    }
}
