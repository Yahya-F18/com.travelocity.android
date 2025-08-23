package com.p063eg.clickstream.partner_central_clickstream.schema_v1.android_sdk;

import com.expedia.bookings.creditcard.presentation.application.jsbridge.NativeJsBridgeConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ExperienceType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/ExperienceType;", "", "(Ljava/lang/String;I)V", "Web", NativeJsBridgeConstants.BRIDGE_NAME, "Voice", "Other", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final class ExperienceType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ExperienceType[] $VALUES;

    @InterfaceC55851c("Web")
    public static final ExperienceType Web = new ExperienceType("Web", 0);

    @InterfaceC55851c("Native App")
    public static final ExperienceType NativeApp = new ExperienceType(NativeJsBridgeConstants.BRIDGE_NAME, 1);

    @InterfaceC55851c("Voice")
    public static final ExperienceType Voice = new ExperienceType("Voice", 2);

    @InterfaceC55851c("Other")
    public static final ExperienceType Other = new ExperienceType("Other", 3);

    private static final /* synthetic */ ExperienceType[] $values() {
        return new ExperienceType[]{Web, NativeApp, Voice, Other};
    }

    static {
        ExperienceType[] experienceTypeArr$values = $values();
        $VALUES = experienceTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(experienceTypeArr$values);
    }

    private ExperienceType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<ExperienceType> getEntries() {
        return $ENTRIES;
    }

    public static ExperienceType valueOf(String str) {
        return (ExperienceType) Enum.valueOf(ExperienceType.class, str);
    }

    public static ExperienceType[] values() {
        return (ExperienceType[]) $VALUES.clone();
    }
}
