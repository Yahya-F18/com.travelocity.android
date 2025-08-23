package com.expedia.hotels.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: HotelDetailConstants.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/hotels/utils/GalleryAnalyticsName;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "PDP_MOSAIC", "PDP_FULL_SCREEN_IMAGE_GALLERY", "PDP_FULL_IMAGE_GALLERY", "ROOMS_AND_RATES_SECTION", "PDP_ROOM_DIALOG_INFO", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class GalleryAnalyticsName {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GalleryAnalyticsName[] $VALUES;

    @NotNull
    private final String value;
    public static final GalleryAnalyticsName PDP_MOSAIC = new GalleryAnalyticsName("PDP_MOSAIC", 0, "PDP_MOSAIC");
    public static final GalleryAnalyticsName PDP_FULL_SCREEN_IMAGE_GALLERY = new GalleryAnalyticsName("PDP_FULL_SCREEN_IMAGE_GALLERY", 1, "PDP_FULL_SCREEN_IMAGE_GALLERY");
    public static final GalleryAnalyticsName PDP_FULL_IMAGE_GALLERY = new GalleryAnalyticsName("PDP_FULL_IMAGE_GALLERY", 2, "PDP_FULL_IMAGE_GALLERY");
    public static final GalleryAnalyticsName ROOMS_AND_RATES_SECTION = new GalleryAnalyticsName("ROOMS_AND_RATES_SECTION", 3, "PDP_ROOMS_AND_RATES");
    public static final GalleryAnalyticsName PDP_ROOM_DIALOG_INFO = new GalleryAnalyticsName("PDP_ROOM_DIALOG_INFO", 4, "PDP_ROOM_INFO");

    private static final /* synthetic */ GalleryAnalyticsName[] $values() {
        return new GalleryAnalyticsName[]{PDP_MOSAIC, PDP_FULL_SCREEN_IMAGE_GALLERY, PDP_FULL_IMAGE_GALLERY, ROOMS_AND_RATES_SECTION, PDP_ROOM_DIALOG_INFO};
    }

    static {
        GalleryAnalyticsName[] galleryAnalyticsNameArr$values = $values();
        $VALUES = galleryAnalyticsNameArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(galleryAnalyticsNameArr$values);
    }

    private GalleryAnalyticsName(String str, int i14, String str2) {
        this.value = str2;
    }

    @NotNull
    public static EnumEntries<GalleryAnalyticsName> getEntries() {
        return $ENTRIES;
    }

    public static GalleryAnalyticsName valueOf(String str) {
        return (GalleryAnalyticsName) Enum.valueOf(GalleryAnalyticsName.class, str);
    }

    public static GalleryAnalyticsName[] values() {
        return (GalleryAnalyticsName[]) $VALUES.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
