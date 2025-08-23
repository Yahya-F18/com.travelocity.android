package com.expedia.hotels.searchresults.tracking;

import com.expedia.hotels.utils.HotelDetailConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AnalyticsData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/tracking/EventGalleryType;", "", "<init>", "(Ljava/lang/String;I)V", HotelDetailConstants.PDP_ANALYTICS_GALLERY_TYPE_SINGLE_VALUE, "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class EventGalleryType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EventGalleryType[] $VALUES;
    public static final EventGalleryType GALLERY_TYPE_SINGLE = new EventGalleryType(HotelDetailConstants.PDP_ANALYTICS_GALLERY_TYPE_SINGLE_VALUE, 0);

    private static final /* synthetic */ EventGalleryType[] $values() {
        return new EventGalleryType[]{GALLERY_TYPE_SINGLE};
    }

    static {
        EventGalleryType[] eventGalleryTypeArr$values = $values();
        $VALUES = eventGalleryTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(eventGalleryTypeArr$values);
    }

    private EventGalleryType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<EventGalleryType> getEntries() {
        return $ENTRIES;
    }

    public static EventGalleryType valueOf(String str) {
        return (EventGalleryType) Enum.valueOf(EventGalleryType.class, str);
    }

    public static EventGalleryType[] values() {
        return (EventGalleryType[]) $VALUES.clone();
    }
}
