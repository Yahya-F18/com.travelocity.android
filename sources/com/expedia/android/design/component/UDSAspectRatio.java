package com.expedia.android.design.component;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: UDSAspectRatio.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSAspectRatio;", "", "attrValue", "", "dimensionRatio", "", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "getAttrValue", "()I", "getDimensionRatio", "()Ljava/lang/String;", "TWENTY_ONE_TO_NINE", "SIXTEEN_TO_NINE", "THREE_TO_TWO", "FOUR_TO_THREE", "ONE_TO_ONE", "THREE_TO_FOUR", "FOUR_TO_ONE", "ASPECT_RATIO_NOT_SET", "Companion", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UDSAspectRatio {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UDSAspectRatio[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    private final int attrValue;

    @NotNull
    private final String dimensionRatio;
    public static final UDSAspectRatio TWENTY_ONE_TO_NINE = new UDSAspectRatio("TWENTY_ONE_TO_NINE", 0, 0, "21:9");
    public static final UDSAspectRatio SIXTEEN_TO_NINE = new UDSAspectRatio("SIXTEEN_TO_NINE", 1, 1, "16:9");
    public static final UDSAspectRatio THREE_TO_TWO = new UDSAspectRatio("THREE_TO_TWO", 2, 2, "3:2");
    public static final UDSAspectRatio FOUR_TO_THREE = new UDSAspectRatio("FOUR_TO_THREE", 3, 3, "4:3");
    public static final UDSAspectRatio ONE_TO_ONE = new UDSAspectRatio("ONE_TO_ONE", 4, 4, "1:1");
    public static final UDSAspectRatio THREE_TO_FOUR = new UDSAspectRatio("THREE_TO_FOUR", 5, 5, "3:4");
    public static final UDSAspectRatio FOUR_TO_ONE = new UDSAspectRatio("FOUR_TO_ONE", 6, 6, "4:1");
    public static final UDSAspectRatio ASPECT_RATIO_NOT_SET = new UDSAspectRatio("ASPECT_RATIO_NOT_SET", 7, -1, "");

    /* compiled from: UDSAspectRatio.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\u0002¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSAspectRatio$Companion;", "", "<init>", "()V", "get", "Lcom/expedia/android/design/component/UDSAspectRatio;", "attrValue", "", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final UDSAspectRatio get(int attrValue) {
            UDSAspectRatio[] uDSAspectRatioArrValues = UDSAspectRatio.values();
            return (attrValue < 0 || attrValue >= uDSAspectRatioArrValues.length + (-1)) ? UDSAspectRatio.ASPECT_RATIO_NOT_SET : uDSAspectRatioArrValues[attrValue];
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ UDSAspectRatio[] $values() {
        return new UDSAspectRatio[]{TWENTY_ONE_TO_NINE, SIXTEEN_TO_NINE, THREE_TO_TWO, FOUR_TO_THREE, ONE_TO_ONE, THREE_TO_FOUR, FOUR_TO_ONE, ASPECT_RATIO_NOT_SET};
    }

    static {
        UDSAspectRatio[] uDSAspectRatioArr$values = $values();
        $VALUES = uDSAspectRatioArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(uDSAspectRatioArr$values);
        INSTANCE = new Companion(null);
    }

    private UDSAspectRatio(String str, int i14, int i15, String str2) {
        this.attrValue = i15;
        this.dimensionRatio = str2;
    }

    @NotNull
    public static EnumEntries<UDSAspectRatio> getEntries() {
        return $ENTRIES;
    }

    public static UDSAspectRatio valueOf(String str) {
        return (UDSAspectRatio) Enum.valueOf(UDSAspectRatio.class, str);
    }

    public static UDSAspectRatio[] values() {
        return (UDSAspectRatio[]) $VALUES.clone();
    }

    public final int getAttrValue() {
        return this.attrValue;
    }

    @NotNull
    public final String getDimensionRatio() {
        return this.dimensionRatio;
    }
}
