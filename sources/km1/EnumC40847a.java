package km1;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ModuleMonitoring.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lkm1/a;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: km1.a */
/* loaded from: classes18.dex */
public final class EnumC40847a {

    /* renamed from: d */
    public static final EnumC40847a f158879d = new EnumC40847a("CRITICAL", 0);

    /* renamed from: e */
    public static final EnumC40847a f158880e = new EnumC40847a("NON_CRITICAL", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC40847a[] f158881f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f158882g;

    static {
        EnumC40847a[] enumC40847aArrM122538a = m122538a();
        f158881f = enumC40847aArrM122538a;
        f158882g = EnumEntriesKt.m123683a(enumC40847aArrM122538a);
    }

    public EnumC40847a(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC40847a[] m122538a() {
        return new EnumC40847a[]{f158879d, f158880e};
    }

    public static EnumC40847a valueOf(String str) {
        return (EnumC40847a) Enum.valueOf(EnumC40847a.class, str);
    }

    public static EnumC40847a[] values() {
        return (EnumC40847a[]) f158881f.clone();
    }
}
