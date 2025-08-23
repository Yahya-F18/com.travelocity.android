package com.p063eg.shareduicomponents.pricesummary;

import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PriceSummaryUsageContext.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/eg/shareduicomponents/pricesummary/r1;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.eg.shareduicomponents.pricesummary.r1 */
/* loaded from: classes2.dex */
public final class EnumC9416r1 {

    /* renamed from: d */
    public static final EnumC9416r1 f46005d = new EnumC9416r1(OneKeyLoyaltyFragment.DEFAULT, 0);

    /* renamed from: e */
    public static final EnumC9416r1 f46006e = new EnumC9416r1("QUICK_PREVIEW", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC9416r1[] f46007f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f46008g;

    static {
        EnumC9416r1[] enumC9416r1ArrM36905a = m36905a();
        f46007f = enumC9416r1ArrM36905a;
        f46008g = EnumEntriesKt.m123683a(enumC9416r1ArrM36905a);
    }

    public EnumC9416r1(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC9416r1[] m36905a() {
        return new EnumC9416r1[]{f46005d, f46006e};
    }

    public static EnumC9416r1 valueOf(String str) {
        return (EnumC9416r1) Enum.valueOf(EnumC9416r1.class, str);
    }

    public static EnumC9416r1[] values() {
        return (EnumC9416r1[]) f46007f.clone();
    }
}
