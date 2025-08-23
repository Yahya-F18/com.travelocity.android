package iv2;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: QueryType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, m122960d2 = {"Liv2/d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iv2.d */
/* loaded from: classes2.dex */
public final class EnumC35661d {

    /* renamed from: d */
    public static final EnumC35661d f136549d = new EnumC35661d("TRIPS_FOR_OFFLINE_VIEW", 0);

    /* renamed from: e */
    public static final /* synthetic */ EnumC35661d[] f136550e;

    /* renamed from: f */
    public static final /* synthetic */ EnumEntries f136551f;

    static {
        EnumC35661d[] enumC35661dArrM106708a = m106708a();
        f136550e = enumC35661dArrM106708a;
        f136551f = EnumEntriesKt.m123683a(enumC35661dArrM106708a);
    }

    public EnumC35661d(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC35661d[] m106708a() {
        return new EnumC35661d[]{f136549d};
    }

    public static EnumC35661d valueOf(String str) {
        return (EnumC35661d) Enum.valueOf(EnumC35661d.class, str);
    }

    public static EnumC35661d[] values() {
        return (EnumC35661d[]) f136550e.clone();
    }
}
