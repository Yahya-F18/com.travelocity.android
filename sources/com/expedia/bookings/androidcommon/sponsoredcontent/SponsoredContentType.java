package com.expedia.bookings.androidcommon.sponsoredcontent;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SponsoredContentType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/sponsoredcontent/SponsoredContentType;", "", "<init>", "(Ljava/lang/String;I)V", "BRL", "PartnerGallery", "Marquee", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SponsoredContentType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SponsoredContentType[] $VALUES;
    public static final SponsoredContentType BRL = new SponsoredContentType("BRL", 0);
    public static final SponsoredContentType PartnerGallery = new SponsoredContentType("PartnerGallery", 1);
    public static final SponsoredContentType Marquee = new SponsoredContentType("Marquee", 2);

    private static final /* synthetic */ SponsoredContentType[] $values() {
        return new SponsoredContentType[]{BRL, PartnerGallery, Marquee};
    }

    static {
        SponsoredContentType[] sponsoredContentTypeArr$values = $values();
        $VALUES = sponsoredContentTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(sponsoredContentTypeArr$values);
    }

    private SponsoredContentType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<SponsoredContentType> getEntries() {
        return $ENTRIES;
    }

    public static SponsoredContentType valueOf(String str) {
        return (SponsoredContentType) Enum.valueOf(SponsoredContentType.class, str);
    }

    public static SponsoredContentType[] values() {
        return (SponsoredContentType[]) $VALUES.clone();
    }
}
