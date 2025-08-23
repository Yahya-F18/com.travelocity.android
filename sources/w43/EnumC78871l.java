package w43;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EGTimelinePeriod.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lw43/l;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w43.l */
/* loaded from: classes3.dex */
public final class EnumC78871l {

    /* renamed from: d */
    public static final EnumC78871l f323630d = new EnumC78871l("ACTIVE", 0);

    /* renamed from: e */
    public static final EnumC78871l f323631e = new EnumC78871l("PAST", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC78871l[] f323632f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f323633g;

    static {
        EnumC78871l[] enumC78871lArrM247610a = m247610a();
        f323632f = enumC78871lArrM247610a;
        f323633g = EnumEntriesKt.m123683a(enumC78871lArrM247610a);
    }

    public EnumC78871l(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC78871l[] m247610a() {
        return new EnumC78871l[]{f323630d, f323631e};
    }

    public static EnumC78871l valueOf(String str) {
        return (EnumC78871l) Enum.valueOf(EnumC78871l.class, str);
    }

    public static EnumC78871l[] values() {
        return (EnumC78871l[]) f323632f.clone();
    }
}
