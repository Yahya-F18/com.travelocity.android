package com.expedia.hotels.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: HotelDetailConstants.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/hotels/utils/HotelAnalyticsEvent;", "", "<init>", "(Ljava/lang/String;I)V", "LIST_IMPRESSION", "THUMBNAIL_CLICK", "THUMBNAIL_CARD_CLICK", "GALLERY_LIST_IMPRESSION", "GALLERY_FILTER_CLICK", "GALLERY_LIST_TYPE_CHANGE", "CHEVRON_ICON_CLICK", "CAROUSEL_SWIPE", "UNKNOWN", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelAnalyticsEvent {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HotelAnalyticsEvent[] $VALUES;
    public static final HotelAnalyticsEvent LIST_IMPRESSION = new HotelAnalyticsEvent("LIST_IMPRESSION", 0);
    public static final HotelAnalyticsEvent THUMBNAIL_CLICK = new HotelAnalyticsEvent("THUMBNAIL_CLICK", 1);
    public static final HotelAnalyticsEvent THUMBNAIL_CARD_CLICK = new HotelAnalyticsEvent("THUMBNAIL_CARD_CLICK", 2);
    public static final HotelAnalyticsEvent GALLERY_LIST_IMPRESSION = new HotelAnalyticsEvent("GALLERY_LIST_IMPRESSION", 3);
    public static final HotelAnalyticsEvent GALLERY_FILTER_CLICK = new HotelAnalyticsEvent("GALLERY_FILTER_CLICK", 4);
    public static final HotelAnalyticsEvent GALLERY_LIST_TYPE_CHANGE = new HotelAnalyticsEvent("GALLERY_LIST_TYPE_CHANGE", 5);
    public static final HotelAnalyticsEvent CHEVRON_ICON_CLICK = new HotelAnalyticsEvent("CHEVRON_ICON_CLICK", 6);
    public static final HotelAnalyticsEvent CAROUSEL_SWIPE = new HotelAnalyticsEvent("CAROUSEL_SWIPE", 7);
    public static final HotelAnalyticsEvent UNKNOWN = new HotelAnalyticsEvent("UNKNOWN", 8);

    private static final /* synthetic */ HotelAnalyticsEvent[] $values() {
        return new HotelAnalyticsEvent[]{LIST_IMPRESSION, THUMBNAIL_CLICK, THUMBNAIL_CARD_CLICK, GALLERY_LIST_IMPRESSION, GALLERY_FILTER_CLICK, GALLERY_LIST_TYPE_CHANGE, CHEVRON_ICON_CLICK, CAROUSEL_SWIPE, UNKNOWN};
    }

    static {
        HotelAnalyticsEvent[] hotelAnalyticsEventArr$values = $values();
        $VALUES = hotelAnalyticsEventArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(hotelAnalyticsEventArr$values);
    }

    private HotelAnalyticsEvent(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<HotelAnalyticsEvent> getEntries() {
        return $ENTRIES;
    }

    public static HotelAnalyticsEvent valueOf(String str) {
        return (HotelAnalyticsEvent) Enum.valueOf(HotelAnalyticsEvent.class, str);
    }

    public static HotelAnalyticsEvent[] values() {
        return (HotelAnalyticsEvent[]) $VALUES.clone();
    }
}
