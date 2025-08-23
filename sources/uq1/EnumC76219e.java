package uq1;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ZoomLayout.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Luq1/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uq1.e */
/* loaded from: classes18.dex */
public final class EnumC76219e {

    /* renamed from: d */
    public static final EnumC76219e f309131d = new EnumC76219e("Main", 0);

    /* renamed from: e */
    public static final EnumC76219e f309132e = new EnumC76219e("Dependent", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC76219e[] f309133f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f309134g;

    static {
        EnumC76219e[] enumC76219eArrM238770a = m238770a();
        f309133f = enumC76219eArrM238770a;
        f309134g = EnumEntriesKt.m123683a(enumC76219eArrM238770a);
    }

    public EnumC76219e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC76219e[] m238770a() {
        return new EnumC76219e[]{f309131d, f309132e};
    }

    public static EnumC76219e valueOf(String str) {
        return (EnumC76219e) Enum.valueOf(EnumC76219e.class, str);
    }

    public static EnumC76219e[] values() {
        return (EnumC76219e[]) f309133f.clone();
    }
}
