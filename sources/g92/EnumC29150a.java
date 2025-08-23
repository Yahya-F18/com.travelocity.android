package g92;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ModuleMonitoring.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lg92/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: g92.a */
/* loaded from: classes19.dex */
public final class EnumC29150a {

    /* renamed from: d */
    public static final EnumC29150a f108246d = new EnumC29150a("CRITICAL", 0);

    /* renamed from: e */
    public static final EnumC29150a f108247e = new EnumC29150a("NON_CRITICAL", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC29150a[] f108248f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f108249g;

    static {
        EnumC29150a[] enumC29150aArrM86789a = m86789a();
        f108248f = enumC29150aArrM86789a;
        f108249g = EnumEntriesKt.m123683a(enumC29150aArrM86789a);
    }

    public EnumC29150a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC29150a[] m86789a() {
        return new EnumC29150a[]{f108246d, f108247e};
    }

    public static EnumC29150a valueOf(String str) {
        return (EnumC29150a) Enum.valueOf(EnumC29150a.class, str);
    }

    public static EnumC29150a[] values() {
        return (EnumC29150a[]) f108248f.clone();
    }
}
