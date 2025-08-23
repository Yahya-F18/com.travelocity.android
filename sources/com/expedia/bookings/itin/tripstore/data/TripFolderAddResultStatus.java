package com.expedia.bookings.itin.tripstore.data;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripFolderAddResponse.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/TripFolderAddResultStatus;", "", "<init>", "(Ljava/lang/String;I)V", ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, "SUCCESS_SOME_PRODUCTS_ALREADY_EXISTED", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripFolderAddResultStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TripFolderAddResultStatus[] $VALUES;
    public static final TripFolderAddResultStatus SUCCESS = new TripFolderAddResultStatus(ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, 0);
    public static final TripFolderAddResultStatus SUCCESS_SOME_PRODUCTS_ALREADY_EXISTED = new TripFolderAddResultStatus("SUCCESS_SOME_PRODUCTS_ALREADY_EXISTED", 1);

    private static final /* synthetic */ TripFolderAddResultStatus[] $values() {
        return new TripFolderAddResultStatus[]{SUCCESS, SUCCESS_SOME_PRODUCTS_ALREADY_EXISTED};
    }

    static {
        TripFolderAddResultStatus[] tripFolderAddResultStatusArr$values = $values();
        $VALUES = tripFolderAddResultStatusArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(tripFolderAddResultStatusArr$values);
    }

    private TripFolderAddResultStatus(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<TripFolderAddResultStatus> getEntries() {
        return $ENTRIES;
    }

    public static TripFolderAddResultStatus valueOf(String str) {
        return (TripFolderAddResultStatus) Enum.valueOf(TripFolderAddResultStatus.class, str);
    }

    public static TripFolderAddResultStatus[] values() {
        return (TripFolderAddResultStatus[]) $VALUES.clone();
    }
}
