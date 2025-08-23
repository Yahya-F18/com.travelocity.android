package com.expedia.bookings.androidcommon.data.lodging;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PdpNTTIComponentListTypes.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/data/lodging/PdpNTTIComponentListTypes;", "", "<init>", "(Ljava/lang/String;I)V", "NTTI_WITH_CONTENT", "APP_LAUNCH", "NTTI_LEGACY", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PdpNTTIComponentListTypes {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PdpNTTIComponentListTypes[] $VALUES;
    public static final PdpNTTIComponentListTypes NTTI_WITH_CONTENT = new PdpNTTIComponentListTypes("NTTI_WITH_CONTENT", 0);
    public static final PdpNTTIComponentListTypes APP_LAUNCH = new PdpNTTIComponentListTypes("APP_LAUNCH", 1);
    public static final PdpNTTIComponentListTypes NTTI_LEGACY = new PdpNTTIComponentListTypes("NTTI_LEGACY", 2);

    private static final /* synthetic */ PdpNTTIComponentListTypes[] $values() {
        return new PdpNTTIComponentListTypes[]{NTTI_WITH_CONTENT, APP_LAUNCH, NTTI_LEGACY};
    }

    static {
        PdpNTTIComponentListTypes[] pdpNTTIComponentListTypesArr$values = $values();
        $VALUES = pdpNTTIComponentListTypesArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(pdpNTTIComponentListTypesArr$values);
    }

    private PdpNTTIComponentListTypes(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<PdpNTTIComponentListTypes> getEntries() {
        return $ENTRIES;
    }

    public static PdpNTTIComponentListTypes valueOf(String str) {
        return (PdpNTTIComponentListTypes) Enum.valueOf(PdpNTTIComponentListTypes.class, str);
    }

    public static PdpNTTIComponentListTypes[] values() {
        return (PdpNTTIComponentListTypes[]) $VALUES.clone();
    }
}
