package com.p063eg.clickstream.partner_central_clickstream.schema_v1.android_sdk;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DeviceType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/DeviceType;", "", "(Ljava/lang/String;I)V", "Desktop", "Mobile", "Tablet", "Alexa", "Robot", "Other", "Unknown", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final class DeviceType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DeviceType[] $VALUES;

    @InterfaceC55851c("Desktop")
    public static final DeviceType Desktop = new DeviceType("Desktop", 0);

    @InterfaceC55851c("Mobile")
    public static final DeviceType Mobile = new DeviceType("Mobile", 1);

    @InterfaceC55851c("Tablet")
    public static final DeviceType Tablet = new DeviceType("Tablet", 2);

    @InterfaceC55851c("Alexa")
    public static final DeviceType Alexa = new DeviceType("Alexa", 3);

    @InterfaceC55851c("Robot")
    public static final DeviceType Robot = new DeviceType("Robot", 4);

    @InterfaceC55851c("Other")
    public static final DeviceType Other = new DeviceType("Other", 5);

    @InterfaceC55851c("Unknown")
    public static final DeviceType Unknown = new DeviceType("Unknown", 6);

    private static final /* synthetic */ DeviceType[] $values() {
        return new DeviceType[]{Desktop, Mobile, Tablet, Alexa, Robot, Other, Unknown};
    }

    static {
        DeviceType[] deviceTypeArr$values = $values();
        $VALUES = deviceTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(deviceTypeArr$values);
    }

    private DeviceType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<DeviceType> getEntries() {
        return $ENTRIES;
    }

    public static DeviceType valueOf(String str) {
        return (DeviceType) Enum.valueOf(DeviceType.class, str);
    }

    public static DeviceType[] values() {
        return (DeviceType[]) $VALUES.clone();
    }
}
