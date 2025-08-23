package ah1;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ChoreographyState.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lah1/f;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "choreography_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ah1.f */
/* loaded from: classes14.dex */
public final class EnumC0863f {

    /* renamed from: d */
    public static final EnumC0863f f4225d = new EnumC0863f("HIDE", 0);

    /* renamed from: e */
    public static final EnumC0863f f4226e = new EnumC0863f("SHOW", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC0863f[] f4227f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f4228g;

    static {
        EnumC0863f[] enumC0863fArrM2726a = m2726a();
        f4227f = enumC0863fArrM2726a;
        f4228g = EnumEntriesKt.m123683a(enumC0863fArrM2726a);
    }

    public EnumC0863f(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC0863f[] m2726a() {
        return new EnumC0863f[]{f4225d, f4226e};
    }

    public static EnumC0863f valueOf(String str) {
        return (EnumC0863f) Enum.valueOf(EnumC0863f.class, str);
    }

    public static EnumC0863f[] values() {
        return (EnumC0863f[]) f4227f.clone();
    }
}
