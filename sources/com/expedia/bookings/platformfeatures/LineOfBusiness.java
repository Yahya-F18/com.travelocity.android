package com.expedia.bookings.platformfeatures;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.analytics.Analytics;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LineOfBusiness.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "", "<init>", "(Ljava/lang/String;I)V", "FLIGHTS", "HOTELS", Analytics.CARS_LOB, "GROUND_TRANSFER", "ITIN", "LX", Constants.PACKAGES_LOB_SURVEY, "PROFILE", "LAUNCH", "CRUISE", "SIMPLIFIED", ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LineOfBusiness {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LineOfBusiness[] $VALUES;
    public static final LineOfBusiness FLIGHTS = new LineOfBusiness("FLIGHTS", 0);
    public static final LineOfBusiness HOTELS = new LineOfBusiness("HOTELS", 1);
    public static final LineOfBusiness CARS = new LineOfBusiness(Analytics.CARS_LOB, 2);
    public static final LineOfBusiness GROUND_TRANSFER = new LineOfBusiness("GROUND_TRANSFER", 3);
    public static final LineOfBusiness ITIN = new LineOfBusiness("ITIN", 4);

    /* renamed from: LX */
    public static final LineOfBusiness f48938LX = new LineOfBusiness("LX", 5);
    public static final LineOfBusiness PACKAGES = new LineOfBusiness(Constants.PACKAGES_LOB_SURVEY, 6);
    public static final LineOfBusiness PROFILE = new LineOfBusiness("PROFILE", 7);
    public static final LineOfBusiness LAUNCH = new LineOfBusiness("LAUNCH", 8);
    public static final LineOfBusiness CRUISE = new LineOfBusiness("CRUISE", 9);
    public static final LineOfBusiness SIMPLIFIED = new LineOfBusiness("SIMPLIFIED", 10);
    public static final LineOfBusiness NONE = new LineOfBusiness(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 11);

    private static final /* synthetic */ LineOfBusiness[] $values() {
        return new LineOfBusiness[]{FLIGHTS, HOTELS, CARS, GROUND_TRANSFER, ITIN, f48938LX, PACKAGES, PROFILE, LAUNCH, CRUISE, SIMPLIFIED, NONE};
    }

    static {
        LineOfBusiness[] lineOfBusinessArr$values = $values();
        $VALUES = lineOfBusinessArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(lineOfBusinessArr$values);
    }

    private LineOfBusiness(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<LineOfBusiness> getEntries() {
        return $ENTRIES;
    }

    public static LineOfBusiness valueOf(String str) {
        return (LineOfBusiness) Enum.valueOf(LineOfBusiness.class, str);
    }

    public static LineOfBusiness[] values() {
        return (LineOfBusiness[]) $VALUES.clone();
    }
}
