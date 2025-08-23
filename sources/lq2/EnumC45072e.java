package lq2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LocationState.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Llq2/e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq2.e */
/* loaded from: classes2.dex */
public final class EnumC45072e {

    /* renamed from: d */
    public static final EnumC45072e f181036d = new EnumC45072e("ORIGIN", 0);

    /* renamed from: e */
    public static final EnumC45072e f181037e = new EnumC45072e("DESTINATION", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC45072e[] f181038f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f181039g;

    static {
        EnumC45072e[] enumC45072eArrM142200a = m142200a();
        f181038f = enumC45072eArrM142200a;
        f181039g = EnumEntriesKt.m123683a(enumC45072eArrM142200a);
    }

    public EnumC45072e(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC45072e[] m142200a() {
        return new EnumC45072e[]{f181036d, f181037e};
    }

    public static EnumC45072e valueOf(String str) {
        return (EnumC45072e) Enum.valueOf(EnumC45072e.class, str);
    }

    public static EnumC45072e[] values() {
        return (EnumC45072e[]) f181038f.clone();
    }
}
