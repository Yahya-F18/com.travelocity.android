package com.p063eg.shareduicomponents.destination.besttimetogo;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DestinationBestTimeToGoGraph.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/eg/shareduicomponents/destination/besttimetogo/k1;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.eg.shareduicomponents.destination.besttimetogo.k1 */
/* loaded from: classes18.dex */
public final class EnumC9183k1 {

    /* renamed from: d */
    public static final EnumC9183k1 f45168d = new EnumC9183k1("EQUALS_SCREEN", 0);

    /* renamed from: e */
    public static final EnumC9183k1 f45169e = new EnumC9183k1("BIGGER_THAN_SCREEN", 1);

    /* renamed from: f */
    public static final EnumC9183k1 f45170f = new EnumC9183k1("MUCH_BIGGER_THAN_SCREEN", 2);

    /* renamed from: g */
    public static final /* synthetic */ EnumC9183k1[] f45171g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f45172h;

    static {
        EnumC9183k1[] enumC9183k1ArrM36159a = m36159a();
        f45171g = enumC9183k1ArrM36159a;
        f45172h = EnumEntriesKt.m123683a(enumC9183k1ArrM36159a);
    }

    public EnumC9183k1(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC9183k1[] m36159a() {
        return new EnumC9183k1[]{f45168d, f45169e, f45170f};
    }

    public static EnumC9183k1 valueOf(String str) {
        return (EnumC9183k1) Enum.valueOf(EnumC9183k1.class, str);
    }

    public static EnumC9183k1[] values() {
        return (EnumC9183k1[]) f45171g.clone();
    }
}
