package f92;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: InsuranceCheckoutLogEvent.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lf92/b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f92.b */
/* loaded from: classes19.dex */
public final class EnumC26617b {

    /* renamed from: d */
    public static final EnumC26617b f97071d = new EnumC26617b("NETWORK", 0);

    /* renamed from: e */
    public static final EnumC26617b f97072e = new EnumC26617b("CACHE", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC26617b[] f97073f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f97074g;

    static {
        EnumC26617b[] enumC26617bArrM78977a = m78977a();
        f97073f = enumC26617bArrM78977a;
        f97074g = EnumEntriesKt.m123683a(enumC26617bArrM78977a);
    }

    public EnumC26617b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC26617b[] m78977a() {
        return new EnumC26617b[]{f97071d, f97072e};
    }

    public static EnumC26617b valueOf(String str) {
        return (EnumC26617b) Enum.valueOf(EnumC26617b.class, str);
    }

    public static EnumC26617b[] values() {
        return (EnumC26617b[]) f97073f.clone();
    }
}
