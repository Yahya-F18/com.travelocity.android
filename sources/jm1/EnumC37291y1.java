package jm1;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CheckoutSignal.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Ljm1/y1;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm1.y1 */
/* loaded from: classes18.dex */
public final class EnumC37291y1 {

    /* renamed from: d */
    public static final EnumC37291y1 f143205d = new EnumC37291y1("CLIENT", 0);

    /* renamed from: e */
    public static final EnumC37291y1 f143206e = new EnumC37291y1("SERVER", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC37291y1[] f143207f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f143208g;

    static {
        EnumC37291y1[] enumC37291y1ArrM111482a = m111482a();
        f143207f = enumC37291y1ArrM111482a;
        f143208g = EnumEntriesKt.m123683a(enumC37291y1ArrM111482a);
    }

    public EnumC37291y1(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC37291y1[] m111482a() {
        return new EnumC37291y1[]{f143205d, f143206e};
    }

    public static EnumC37291y1 valueOf(String str) {
        return (EnumC37291y1) Enum.valueOf(EnumC37291y1.class, str);
    }

    public static EnumC37291y1[] values() {
        return (EnumC37291y1[]) f143207f.clone();
    }
}
