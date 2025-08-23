package com.expedia.hotels.searchresults.tracking;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AnalyticsData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/tracking/EventGalleryName;", "", "<init>", "(Ljava/lang/String;I)V", "SRP_PROPERTY_CARD_MULTI_IMAGE_GRID", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class EventGalleryName {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EventGalleryName[] $VALUES;
    public static final EventGalleryName SRP_PROPERTY_CARD_MULTI_IMAGE_GRID = new EventGalleryName("SRP_PROPERTY_CARD_MULTI_IMAGE_GRID", 0);

    private static final /* synthetic */ EventGalleryName[] $values() {
        return new EventGalleryName[]{SRP_PROPERTY_CARD_MULTI_IMAGE_GRID};
    }

    static {
        EventGalleryName[] eventGalleryNameArr$values = $values();
        $VALUES = eventGalleryNameArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(eventGalleryNameArr$values);
    }

    private EventGalleryName(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<EventGalleryName> getEntries() {
        return $ENTRIES;
    }

    public static EventGalleryName valueOf(String str) {
        return (EventGalleryName) Enum.valueOf(EventGalleryName.class, str);
    }

    public static EventGalleryName[] values() {
        return (EventGalleryName[]) $VALUES.clone();
    }
}
