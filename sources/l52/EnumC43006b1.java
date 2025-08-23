package l52;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PriceLockupFareExpandoCard.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Ll52/b1;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l52.b1 */
/* loaded from: classes19.dex */
public final class EnumC43006b1 {

    /* renamed from: d */
    public static final EnumC43006b1 f171428d = new EnumC43006b1("LEFT", 0);

    /* renamed from: e */
    public static final EnumC43006b1 f171429e = new EnumC43006b1("RIGHT", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC43006b1[] f171430f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f171431g;

    static {
        EnumC43006b1[] enumC43006b1ArrM135625a = m135625a();
        f171430f = enumC43006b1ArrM135625a;
        f171431g = EnumEntriesKt.m123683a(enumC43006b1ArrM135625a);
    }

    public EnumC43006b1(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC43006b1[] m135625a() {
        return new EnumC43006b1[]{f171428d, f171429e};
    }

    public static EnumC43006b1 valueOf(String str) {
        return (EnumC43006b1) Enum.valueOf(EnumC43006b1.class, str);
    }

    public static EnumC43006b1[] values() {
        return (EnumC43006b1[]) f171430f.clone();
    }
}
