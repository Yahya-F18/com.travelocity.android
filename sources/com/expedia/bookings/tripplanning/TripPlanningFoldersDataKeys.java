package com.expedia.bookings.tripplanning;

import com.expedia.bookings.androidcommon.utils.LaunchDataItem;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripPlanningFoldersDataKeys.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/TripPlanningFoldersDataKeys;", "", Element.JSON_PROPERTY_KEY, "", "<init>", "(Ljava/lang/String;II)V", "getKey", "()I", "SECTION_HEADER_VIEW", "DESTINATION_VIEW", "SEARCH_CARD", "FLIGHT_SEARCH_DETAIL_CARD", "CAROUSEL", "SECTION_SUBHEADER_VIEW", "COUPON_BANNER", "PULL_REFRESH_MESSAGE", "HOTEL_XSELL_BANNER", "DIRECT_WORD", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TripPlanningFoldersDataKeys {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TripPlanningFoldersDataKeys[] $VALUES;
    public static final TripPlanningFoldersDataKeys CAROUSEL;
    public static final TripPlanningFoldersDataKeys COUPON_BANNER;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final TripPlanningFoldersDataKeys DESTINATION_VIEW;
    public static final TripPlanningFoldersDataKeys DIRECT_WORD;
    public static final TripPlanningFoldersDataKeys FLIGHT_SEARCH_DETAIL_CARD;
    public static final TripPlanningFoldersDataKeys HOTEL_XSELL_BANNER;
    public static final TripPlanningFoldersDataKeys PULL_REFRESH_MESSAGE;
    public static final TripPlanningFoldersDataKeys SEARCH_CARD;
    public static final TripPlanningFoldersDataKeys SECTION_HEADER_VIEW;
    public static final TripPlanningFoldersDataKeys SECTION_SUBHEADER_VIEW;

    @NotNull
    private static final Map<Integer, TripPlanningFoldersDataKeys> map;
    private final int key;

    /* compiled from: TripPlanningFoldersDataKeys.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/tripplanning/TripPlanningFoldersDataKeys$Companion;", "", "<init>", "()V", "map", "", "", "Lcom/expedia/bookings/tripplanning/TripPlanningFoldersDataKeys;", "fromKey", Element.JSON_PROPERTY_KEY, "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TripPlanningFoldersDataKeys fromKey(int key) {
            return (TripPlanningFoldersDataKeys) C41077t.m123591k(TripPlanningFoldersDataKeys.map, Integer.valueOf(key));
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ TripPlanningFoldersDataKeys[] $values() {
        return new TripPlanningFoldersDataKeys[]{SECTION_HEADER_VIEW, DESTINATION_VIEW, SEARCH_CARD, FLIGHT_SEARCH_DETAIL_CARD, CAROUSEL, SECTION_SUBHEADER_VIEW, COUPON_BANNER, PULL_REFRESH_MESSAGE, HOTEL_XSELL_BANNER, DIRECT_WORD};
    }

    static {
        int i14 = LaunchDataItem.SECTION_HEADER_VIEW;
        TripPlanningFoldersDataKeys tripPlanningFoldersDataKeys = new TripPlanningFoldersDataKeys("SECTION_HEADER_VIEW", 0, i14);
        SECTION_HEADER_VIEW = tripPlanningFoldersDataKeys;
        TripPlanningFoldersDataKeys tripPlanningFoldersDataKeys2 = new TripPlanningFoldersDataKeys("DESTINATION_VIEW", 1, 101);
        DESTINATION_VIEW = tripPlanningFoldersDataKeys2;
        TripPlanningFoldersDataKeys tripPlanningFoldersDataKeys3 = new TripPlanningFoldersDataKeys("SEARCH_CARD", 2, 102);
        SEARCH_CARD = tripPlanningFoldersDataKeys3;
        TripPlanningFoldersDataKeys tripPlanningFoldersDataKeys4 = new TripPlanningFoldersDataKeys("FLIGHT_SEARCH_DETAIL_CARD", 3, 103);
        FLIGHT_SEARCH_DETAIL_CARD = tripPlanningFoldersDataKeys4;
        TripPlanningFoldersDataKeys tripPlanningFoldersDataKeys5 = new TripPlanningFoldersDataKeys("CAROUSEL", 4, 106);
        CAROUSEL = tripPlanningFoldersDataKeys5;
        TripPlanningFoldersDataKeys tripPlanningFoldersDataKeys6 = new TripPlanningFoldersDataKeys("SECTION_SUBHEADER_VIEW", 5, 107);
        SECTION_SUBHEADER_VIEW = tripPlanningFoldersDataKeys6;
        int i15 = LaunchDataItem.COUPON_CARD;
        TripPlanningFoldersDataKeys tripPlanningFoldersDataKeys7 = new TripPlanningFoldersDataKeys("COUPON_BANNER", 6, i15);
        COUPON_BANNER = tripPlanningFoldersDataKeys7;
        int i16 = LaunchDataItem.PULL_REFRESH_MESSAGE;
        TripPlanningFoldersDataKeys tripPlanningFoldersDataKeys8 = new TripPlanningFoldersDataKeys("PULL_REFRESH_MESSAGE", 7, i16);
        PULL_REFRESH_MESSAGE = tripPlanningFoldersDataKeys8;
        TripPlanningFoldersDataKeys tripPlanningFoldersDataKeys9 = new TripPlanningFoldersDataKeys("HOTEL_XSELL_BANNER", 8, 108);
        HOTEL_XSELL_BANNER = tripPlanningFoldersDataKeys9;
        TripPlanningFoldersDataKeys tripPlanningFoldersDataKeys10 = new TripPlanningFoldersDataKeys("DIRECT_WORD", 9, 109);
        DIRECT_WORD = tripPlanningFoldersDataKeys10;
        TripPlanningFoldersDataKeys[] tripPlanningFoldersDataKeysArr$values = $values();
        $VALUES = tripPlanningFoldersDataKeysArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(tripPlanningFoldersDataKeysArr$values);
        INSTANCE = new Companion(null);
        map = C41077t.m123594n(TuplesKt.m122991a(Integer.valueOf(i14), tripPlanningFoldersDataKeys), TuplesKt.m122991a(101, tripPlanningFoldersDataKeys2), TuplesKt.m122991a(102, tripPlanningFoldersDataKeys3), TuplesKt.m122991a(103, tripPlanningFoldersDataKeys4), TuplesKt.m122991a(106, tripPlanningFoldersDataKeys5), TuplesKt.m122991a(107, tripPlanningFoldersDataKeys6), TuplesKt.m122991a(Integer.valueOf(i15), tripPlanningFoldersDataKeys7), TuplesKt.m122991a(Integer.valueOf(i16), tripPlanningFoldersDataKeys8), TuplesKt.m122991a(108, tripPlanningFoldersDataKeys9), TuplesKt.m122991a(109, tripPlanningFoldersDataKeys10));
    }

    private TripPlanningFoldersDataKeys(String str, int i14, int i15) {
        this.key = i15;
    }

    @NotNull
    public static EnumEntries<TripPlanningFoldersDataKeys> getEntries() {
        return $ENTRIES;
    }

    public static TripPlanningFoldersDataKeys valueOf(String str) {
        return (TripPlanningFoldersDataKeys) Enum.valueOf(TripPlanningFoldersDataKeys.class, str);
    }

    public static TripPlanningFoldersDataKeys[] values() {
        return (TripPlanningFoldersDataKeys[]) $VALUES.clone();
    }

    public final int getKey() {
        return this.key;
    }
}
