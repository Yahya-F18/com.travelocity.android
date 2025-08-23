package com.p063eg.clickstream.partner_central_clickstream.schema_v1.android_application;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PageProductLine.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m122960d2 = {"Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/PageProductLine;", "", "(Ljava/lang/String;I)V", "Lodging", "Flight", "Car", "Cruise", "Activity", "GroundTransportation", "Package", "Insurance", "Rail", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final class PageProductLine {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PageProductLine[] $VALUES;

    @InterfaceC55851c("Lodging")
    public static final PageProductLine Lodging = new PageProductLine("Lodging", 0);

    @InterfaceC55851c("Flight")
    public static final PageProductLine Flight = new PageProductLine("Flight", 1);

    @InterfaceC55851c("Car")
    public static final PageProductLine Car = new PageProductLine("Car", 2);

    @InterfaceC55851c("Cruise")
    public static final PageProductLine Cruise = new PageProductLine("Cruise", 3);

    @InterfaceC55851c("Activity")
    public static final PageProductLine Activity = new PageProductLine("Activity", 4);

    @InterfaceC55851c("Ground Transportation")
    public static final PageProductLine GroundTransportation = new PageProductLine("GroundTransportation", 5);

    @InterfaceC55851c("Package")
    public static final PageProductLine Package = new PageProductLine("Package", 6);

    @InterfaceC55851c("Insurance")
    public static final PageProductLine Insurance = new PageProductLine("Insurance", 7);

    @InterfaceC55851c("Rail")
    public static final PageProductLine Rail = new PageProductLine("Rail", 8);

    private static final /* synthetic */ PageProductLine[] $values() {
        return new PageProductLine[]{Lodging, Flight, Car, Cruise, Activity, GroundTransportation, Package, Insurance, Rail};
    }

    static {
        PageProductLine[] pageProductLineArr$values = $values();
        $VALUES = pageProductLineArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(pageProductLineArr$values);
    }

    private PageProductLine(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<PageProductLine> getEntries() {
        return $ENTRIES;
    }

    public static PageProductLine valueOf(String str) {
        return (PageProductLine) Enum.valueOf(PageProductLine.class, str);
    }

    public static PageProductLine[] values() {
        return (PageProductLine[]) $VALUES.clone();
    }
}
